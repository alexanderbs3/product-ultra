package br.leetjourney.productultra.service;

import br.leetjourney.productultra.dto.response.ProductResponseDTO;
import br.leetjourney.productultra.model.Product;
import br.leetjourney.productultra.repo.ProductRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repository;
    private final RabbitTemplate rabbitTemplate;

    // Nome da fila deve ser o mesmo definido na sua RabbitMQConfig
    private static final String QUEUE_NAME = "product-creation-queue";

    @CircuitBreaker(name = "productService", fallbackMethod = "fallbackFindById")
    @Cacheable(value = "products", key = "#id")
    public ProductResponseDTO findById(Long id) {
        log.info("Buscando produto ID {} no banco...", id);
        return repository.findById(id)
                .map(ProductResponseDTO::fromEntity)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
    }

    public ProductResponseDTO fallbackFindById(Long id, Throwable t) {
        log.error("Circuito aberto ou falha para ID {}. Motivo: {}", id, t.getMessage());
        return new ProductResponseDTO(id, "Serviço Indisponível (Fallback)",
                "O sistema está operando em modo de segurança.", BigDecimal.ZERO);
    }

    // CORREÇÃO: Adicionado envio para RabbitMQ e limpeza de cache de página
    @CacheEvict(value = "products_page", allEntries = true)
    public ProductResponseDTO save(Product product) {
        log.info("Salvando novo produto no MySQL");
        Product saved = repository.save(product);
        ProductResponseDTO response = ProductResponseDTO.fromEntity(saved);

        // ENVIO PARA O RABBITMQ - Agora a mensagem aparecerá no painel!
        try {
            log.info("Enviando notificação de criação para a fila: {}", QUEUE_NAME);
            rabbitTemplate.convertAndSend(QUEUE_NAME, response);
        } catch (Exception e) {
            log.error("Falha ao enviar mensagem para o RabbitMQ: {}", e.getMessage());
            // Opcional: tratar se o salvamento deve falhar se a mensageria falhar
        }

        return response;
    }

    @CachePut(value = "products", key = "#product.id")
    @CacheEvict(value = "products_page", allEntries = true)
    public ProductResponseDTO update(Product product) {
        log.info("Atualizando produto ID {} no MySQL e Redis", product.getId());
        Product update = repository.save(product);
        return ProductResponseDTO.fromEntity(update);
    }

    @CacheEvict(value = {"products", "products_page"}, key = "#id", allEntries = false)
    public void delete(Long id) {
        log.info("Removendo produto ID {} do MySQL e Redis", id);
        repository.deleteById(id);
    }

    @Cacheable(value = "products_page", key = "#pageable.pageNumber + '-' + #pageable.pageSize")
    public Page<ProductResponseDTO> findAll(Pageable pageable) {
        log.info("Buscando página {} no MySQL", pageable.getPageNumber());
        return repository.findAll(pageable)
                .map(ProductResponseDTO::fromEntity);
    }
}
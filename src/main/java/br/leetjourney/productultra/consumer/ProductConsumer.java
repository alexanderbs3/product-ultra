package br.leetjourney.productultra.consumer;

import br.leetjourney.productultra.config.RabbitConfig;
import br.leetjourney.productultra.dto.response.ProductResponseDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j

public class ProductConsumer {
    @RabbitListener(queues = RabbitConfig.QUEUE_NAME)
    public void consume(ProductResponseDTO product){
        log.info("--------------------------------------------------");
        log.info("### NOVO PRODUTO DETECTADO NA FILA ###");
        log.info("ID: {}", product.id());
        log.info("Nome: {}", product.name());
        log.info("Preço: R$ {}", product.price());
        log.info("--------------------------------------------------");
    }
}

package br.leetjourney.productultra.controller;

import br.leetjourney.productultra.dto.response.ProductResponseDTO;
import br.leetjourney.productultra.model.Product;
import br.leetjourney.productultra.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;

    @Value("${INSTANCE_NAME:unknown}")
    private String instanceName;


    @PostMapping
    public ResponseEntity<ProductResponseDTO> create(@RequestBody Product product) {
        return ResponseEntity.ok(service.save(product));
    }


    @GetMapping
    public ResponseEntity<Page<ProductResponseDTO>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(service.findAll(pageable));
    }

    @GetMapping("{id}")
    public ResponseEntity<ProductResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok()
                .header("X-Instance-Name", instanceName) // Adicionamos no Header
                .body(service.findById(id));
    }

    @PutMapping("{id}")
    public ResponseEntity<ProductResponseDTO> update(@PathVariable Long id, @RequestBody Product product) {
        product.setId(id);
        return ResponseEntity.ok(service.update(product));

    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

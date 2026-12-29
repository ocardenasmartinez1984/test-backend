package com.example.backend.product;

import java.time.Instant;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private static final Logger log = LoggerFactory.getLogger(ProductService.class);

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> findAll() {
        return repository.findAll();
    }

    public Product findById(Long id) {
        log.debug("Buscando producto id={}", id);
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public Product create(ProductRequest request) {
        log.info("Guardando producto nuevo name={} price={}", request.name(), request.price());
        Product product = new Product(null, request.name(), request.price(), Instant.now());
        return repository.save(product);
    }

    public Product update(Long id, ProductRequest request) {
        log.info("Actualizando producto id={} name={} price={}", id, request.name(), request.price());
        return repository.update(id, new Product(null, request.name(), request.price(), null))
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public void delete(Long id) {
        log.info("Eliminando producto id={}", id);
        if (!repository.deleteById(id)) {
            log.warn("Intento de eliminar producto inexistente id={}", id);
            throw new ProductNotFoundException(id);
        }
    }
}

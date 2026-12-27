package com.example.backend.product;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Repository;

@Repository
public class ProductRepository {

    private final ConcurrentMap<Long, Product> products = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong();

    public List<Product> findAll() {
        return List.copyOf(products.values());
    }

    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(products.get(id));
    }

    public Product save(Product product) {
        long id = idGenerator.incrementAndGet();
        Product saved = product.withId(id);
        products.put(id, saved);
        return saved;
    }

    public Optional<Product> update(Long id, Product product) {
        return findById(id).map(existing -> {
            Product updated = new Product(existing.id(), product.name(), product.price(), existing.createdAt());
            products.put(id, updated);
            return updated;
        });
    }

    public boolean deleteById(Long id) {
        return products.remove(id) != null;
    }
}

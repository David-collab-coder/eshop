package dev.code.shop.service;

import dev.code.shop.events.ProductCreatedEvent;
import dev.code.shop.events.ProductRemovedEvent;
import dev.code.shop.exceptions.ProductNotFoundException;
import dev.code.shop.model.Product;
import dev.code.shop.repository.ProductRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class ProductService {

    private final ApplicationEventPublisher eventPublisher;
    private final ProductRepository productRepository;

    public ProductService(ApplicationEventPublisher eventPublisher, ProductRepository productRepository) {
        this.eventPublisher = eventPublisher;
        this.productRepository = productRepository;
    }

    public Iterable<Product> findAll() {
        return productRepository.findAll();
    }

    public Product create(Product product) {
        var savedProduct = productRepository.save(product);
        eventPublisher.publishEvent(new ProductCreatedEvent(product.getProductId(),product.getCreatedAt()));
        return savedProduct;
    }

    public Product getProduct(String name){
        return productRepository.findByProductName(name).orElseThrow(() -> new ProductNotFoundException("product "+name+"not found"));
    }

    public void removeProduct(UUID uuid){
        this.productRepository.deleteById(uuid);
        this.eventPublisher.publishEvent(new ProductRemovedEvent(uuid, LocalDateTime.now()));
    }
}

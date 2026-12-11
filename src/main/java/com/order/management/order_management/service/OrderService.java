package com.order.management.order_management.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.order.management.order_management.config.RatingClientService;
import com.order.management.order_management.entity.ProductEntity;
import com.order.management.order_management.exception.ProductNotFoundException;
import com.order.management.order_management.repository.OrderRepository;

import io.github.resilience4j.ratelimiter.annotation.RateLimiter;

@Service
public class OrderService {

    private static final Logger log = LoggerFactory.getLogger(OrderService.class);
    private static final long MIN_RATING = 500;   // check this value against your rating service

    private final OrderRepository orderRepository;
    private final RatingClientService ratingClientService;

    public OrderService(OrderRepository orderRepository,
                        RatingClientService ratingClientService) {
        this.orderRepository = orderRepository;
        this.ratingClientService = ratingClientService;
    }

    @Cacheable(value = "productList")
    public List<ProductEntity> fetchAllProduct() {
        List<ProductEntity> productList = orderRepository.findAll();

        if (productList.isEmpty()) {
            throw new ProductNotFoundException("Product List is Empty");
        }
        return productList;
    }

    @Cacheable(value = "products", key = "#id", sync = true)
    public ProductEntity fetchProduct(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException("Product is not Available This id: " + id));
    }

    @RateLimiter(name = "saveProduct", fallbackMethod = "saveProductRateLimitFallback")
    @Caching(
        put   = @CachePut(value = "products", key = "#result.productId"),
        evict = @CacheEvict(value = "productList", allEntries = true)
    )
    public ProductEntity saveProduct(ProductEntity product) {

        Long rating = ratingClientService.getRatingValue(product.getProductId());
        log.debug("Rating received for product {}: {}", product.getProductId(), rating);

        if (rating == null || rating <= MIN_RATING) {
            throw new ProductNotFoundException(
                    "Product rating is low: " + product.getProductId());
        }

        return orderRepository.save(product);
    }

    
    @Caching(evict = {
        @CacheEvict(value = "products", key = "#id"),
        @CacheEvict(value = "productList", allEntries = true)
    })
    public String deleteProduct(Long id) {
        if (!orderRepository.existsById(id)) {
            throw new ProductNotFoundException("product is not Found id : " + id);
        }
        orderRepository.deleteById(id);
        return "Order is Deleted";
    }
    
    
    public ProductEntity saveProductRateLimitFallback(ProductEntity product, Throwable ex) {
        if (ex instanceof RuntimeException re
                && !(ex instanceof io.github.resilience4j.ratelimiter.RequestNotPermitted)) {
            throw re;
        }
        log.warn("Rate limit exceeded for saveProduct, productId {}", product.getProductId());
        throw new ResponseStatusException(
                HttpStatus.TOO_MANY_REQUESTS,
                "Too many requests. Please try again later.");
    }
}
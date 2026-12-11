package com.order.management.order_management.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;

@Service
public class RatingClientService {

    private static final Logger log = LoggerFactory.getLogger(RatingClientService.class);

    private final RestClient restClient;

    public RatingClientService(RestClient restClient) {
        this.restClient = restClient;
    }

    @Retry(name = "ratingService", fallbackMethod = "ratingFallback")
    @CircuitBreaker(name = "ratingService", fallbackMethod = "ratingFallback")
    public Long getRatingValue(Long productId) {
        log.info("Calling Rating Service for productId {}", productId);

        return restClient.get()
                .uri("/reviews/rating/{productId}", productId)
                .retrieve()
                .body(Long.class);
    }

    // Same return type (Long) and same parameters, plus Throwable at the end.
    // Runs when the call fails OR when the circuit is OPEN.
    public Long ratingFallback(Long productId, Throwable ex) {
        log.error("Fallback executed for productId {}: {} - {}",
                productId, ex.getClass().getSimpleName(), ex.getMessage());

        throw new ResponseStatusException(
                HttpStatus.SERVICE_UNAVAILABLE,
                "Rating Service is currently unavailable. Please try again later.");
    }
}
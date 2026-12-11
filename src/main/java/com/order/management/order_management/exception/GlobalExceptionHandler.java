package com.order.management.order_management.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import io.github.resilience4j.ratelimiter.RequestNotPermitted;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(ProductNotFoundException.class)
	public ResponseEntity<String> handleNotFound(ProductNotFoundException ex){
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
	}
	
	@ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, Object>> handleInvalidJson(
            HttpMessageNotReadableException ex) {

        Map<String, Object> response = new HashMap<>();

        response.put("status", 400);
        response.put("error", "Bad Request");
        response.put("message", "Invalid request body. Please check JSON fields and data types.");

        return new ResponseEntity<>(
                response,
                HttpStatus.BAD_REQUEST
        );
    }
	
	@ExceptionHandler(RequestNotPermitted.class)
	public ResponseEntity<String> handleRateLimit(RequestNotPermitted ex) {
	    return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS)
	            .body("Too many requests. Please try again later.");
	}

}

package com.order.management.order_management.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.order.management.order_management.entity.ProductEntity;
import com.order.management.order_management.service.OrderService;

@RestController
@RequestMapping("product")
public class OrderController {
	
	private OrderService orderService;
	
	public OrderController(OrderService orderService) {
		this.orderService = orderService;
		
	}
	
	
	@GetMapping()
	public ResponseEntity<List<ProductEntity>> fetchAllProductDetails() {
		
		List<ProductEntity> allProduct = orderService.fetchAllProduct();
		
		 return ResponseEntity.ok(allProduct);
		
		
	}
	
	@GetMapping("/product/{id}")
	public ResponseEntity<ProductEntity> fetchProductDetails(@PathVariable Long id) {
		System.out.println("id");
		ProductEntity fetchProduct = orderService.fetchProduct(id);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(fetchProduct);
		
	}
	
	@PostMapping("/product")
	public ResponseEntity<ProductEntity> savaProductDetails( @Validated @RequestBody ProductEntity orderEntity) {
		ProductEntity saveProduct = orderService.saveProduct(orderEntity);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveProduct);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteProductById(@PathVariable Long id){
		
		String deleteProduct = orderService.deleteProduct(id);
		return ResponseEntity.ok(deleteProduct);
		
	}
	
	

}

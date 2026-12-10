package com.order.management.order_management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.order.management.order_management.entity.ProductEntity;
import com.order.management.order_management.exception.ProductNotFoundException;
import com.order.management.order_management.repository.OrderRepository;

@Service
public class OrderService {
	
	private OrderRepository orderRepository;
	
	public OrderService(OrderRepository orderRepository) {
		this.orderRepository = orderRepository;
	}
	
	public List<ProductEntity> fetchAllProduct() {
		List<ProductEntity> productList = orderRepository.findAll();
		
		if(productList.isEmpty()) {
			throw new ProductNotFoundException("Product List is Empty");
		}
		
		return productList;
	}
	
	public ProductEntity fetchProduct(Long id) {
		return orderRepository.findById(id)
				.orElseThrow(() -> 
				new ProductNotFoundException("Product is not Available This id: " + id));

	}
	
	public String saveProduct(ProductEntity order) {
		orderRepository.save(order);
		return  "Product is saved";
		
	}
	
	public String deleteProduct(Long id) {
		if(!orderRepository.existsById(id)) {
			throw new ProductNotFoundException("product is not Found id : "+id);
		}
		orderRepository.deleteById(id);
		return "Order is Deleted";
	}

}

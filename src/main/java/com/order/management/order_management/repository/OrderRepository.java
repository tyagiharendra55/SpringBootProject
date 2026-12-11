package com.order.management.order_management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.order.management.order_management.entity.ProductEntity;

@Repository
public interface OrderRepository extends JpaRepository<ProductEntity,Long > {
	
    List<ProductEntity> findByProductName(String productName);
    List<ProductEntity> findByProductQuantity(int quantity);
    List<ProductEntity> findByProductNameAndProductQuantity(
            String productName, int quantity);


}

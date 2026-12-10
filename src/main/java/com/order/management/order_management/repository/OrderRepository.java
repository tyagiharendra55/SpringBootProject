package com.order.management.order_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.order.management.order_management.entity.ProductEntity;

@Repository
public interface OrderRepository extends JpaRepository<ProductEntity,Long > {

}

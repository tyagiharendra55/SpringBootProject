package com.order.management.order_management.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;

@Entity
@Table(
	    name = "products",
	    indexes = {
	        @Index(
	            name = "idx_product_name",
	            columnList = "product_name"
	        ),
	        @Index(
	            name = "idx_product_quantity",
	            columnList = "product_quantity"
	        ),
	        @Index(
	            name = "idx_product_name_quantity",
	            columnList = "product_name, product_quantity"
	        )
	    }
	)
public class ProductEntity {
	
	@Id
	private Long productId;
	@Column(name ="product_name")
	private String productName;
	@Column(name = "product_quantity")
	private Long productQuantity;
	
	public ProductEntity() {
		
	}

	public ProductEntity(Long productId, String productName, Long productQuantity) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.productQuantity = productQuantity;
	}

	public Long getProductId() {
		return productId;
	}

	public void setProductId(Long productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public Long getProductQuantity() {
		return productQuantity;
	}

	public void setProductQuantity(Long productQuantity) {
		this.productQuantity = productQuantity;
	}

	@Override
	public String toString() {
		return "ProductEntity [productId=" + productId + ", productName=" + productName + ", productQuantity="
				+ productQuantity + "]";
	}
	
	
	

	
	
	

}

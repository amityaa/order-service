package com.amit.orderlab.order_service;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "orders")
public class Order {

	@Id
	private UUID id;

	@Column(name = "product_code", nullable = false, columnDefinition = "text")
	private String productCode;

	@Column(nullable = false)
	private int quantity;

	@Column(name = "unit_price", nullable = false, precision = 12, scale = 2)
	private BigDecimal unitPrice;

	@Column(nullable = false, columnDefinition = "text")
	private String status;

	@Column(name = "created_at", nullable = false)
	private Instant createdAt;

	protected Order() {
	}

	public Order(String productCode, int quantity, BigDecimal unitPrice) {
		this.id = UUID.randomUUID();
		this.productCode = productCode;
		this.quantity = quantity;
		this.unitPrice = unitPrice;
		this.status = "CREATED";
		this.createdAt = Instant.now();
	}

	public UUID getId() {
		return id;
	}

	public String getProductCode() {
		return productCode;
	}

	public int getQuantity() {
		return quantity;
	}

	public BigDecimal getUnitPrice() {
		return unitPrice;
	}

	public String getStatus() {
		return status;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}
}

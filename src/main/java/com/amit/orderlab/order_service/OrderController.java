package com.amit.orderlab.order_service;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@RestController
class OrderController {

	private static final BigDecimal MAX_UNIT_PRICE = new BigDecimal("9999999999.99");

	private final OrderRepository orderRepository;

	OrderController(OrderRepository orderRepository) {
		this.orderRepository = orderRepository;
	}

	@GetMapping("/orders/{id}")
	OrderResponse findById(@PathVariable UUID id) {
		Order order = orderRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found"));
		return new OrderResponse(order.getId(), order.getProductCode(), order.getQuantity(),
				order.getUnitPrice(), order.getStatus(), order.getCreatedAt());
	}

	@PostMapping("/orders")
	@ResponseStatus(HttpStatus.CREATED)
	CreateOrderResponse create(@RequestBody CreateOrderRequest request) {
		if (request.productCode() == null || request.productCode().isBlank()) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "productCode must not be blank");
		}
		int quantity = positiveQuantity(request.quantity());
		BigDecimal price = request.unitPrice();
		if (price == null || price.signum() < 0 || price.scale() > 2 || price.compareTo(MAX_UNIT_PRICE) > 0) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "unitPrice must fit NUMERIC(12, 2) and be nonnegative");
		}

		Order saved = orderRepository.save(new Order(request.productCode(), quantity, price));
		return new CreateOrderResponse(saved.getId());
	}

	private static int positiveQuantity(BigDecimal quantity) {
		if (quantity != null && quantity.signum() > 0) {
			try {
				return quantity.intValueExact();
			} catch (ArithmeticException ex) {
				throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "quantity must be a positive 32-bit integer", ex);
			}
		}
		throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "quantity must be a positive 32-bit integer");
	}

	record CreateOrderRequest(String productCode, BigDecimal quantity, BigDecimal unitPrice) {
	}

	record CreateOrderResponse(UUID id) {
	}

	record OrderResponse(UUID id, String productCode, int quantity, BigDecimal unitPrice, String status,
						 Instant createdAt) {
	}
}

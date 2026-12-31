package com.amit.orderlab.order_service;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@EnabledIfEnvironmentVariable(named = "RUN_POSTGRES_TESTS", matches = "true")
@SpringBootTest
@Transactional
class OrderRepositoryPostgresTest {

	@Autowired
	private OrderRepository orderRepository;

	@Autowired
	private EntityManager entityManager;

	@Autowired
	private WebApplicationContext webApplicationContext;

	@Test
	void createsOrderThroughHttpEndpoint() throws Exception {
		var mvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
		mvc.perform(post("/orders").contentType(MediaType.APPLICATION_JSON)
				.content("""
						{"productCode":"TEST-PRODUCT","quantity":2.5,"unitPrice":12.34}
						"""))
				.andExpect(status().isBadRequest());

		String response = mvc.perform(post("/orders").contentType(MediaType.APPLICATION_JSON)
				.content("""
						{"productCode":"TEST-PRODUCT","quantity":2,"unitPrice":12.34}
						"""))
				.andExpect(status().isCreated())
				.andReturn().getResponse().getContentAsString();
		UUID id = UUID.fromString(new ObjectMapper().readTree(response).path("id").asText());

		entityManager.flush();
		entityManager.clear();
		assertThat(orderRepository.findById(id).orElseThrow())
				.extracting("productCode", "quantity", "unitPrice", "status")
				.containsExactly("TEST-PRODUCT", 2, new BigDecimal("12.34"), "CREATED");
	}

	@Test
	void retrievesOrderThroughHttpEndpoint() throws Exception {
		var mvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
		Order order = orderRepository.saveAndFlush(new Order("TEST-PRODUCT", 2, new BigDecimal("12.34")));
		entityManager.clear();

		mvc.perform(get("/orders/{id}", order.getId()))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(order.getId().toString()))
				.andExpect(jsonPath("$.productCode").value("TEST-PRODUCT"))
				.andExpect(jsonPath("$.quantity").value(2))
				.andExpect(jsonPath("$.unitPrice").value(12.34))
				.andExpect(jsonPath("$.status").value("CREATED"))
				.andExpect(jsonPath("$.createdAt").isString());
		mvc.perform(get("/orders/{id}", "invalid")).andExpect(status().isBadRequest());
		mvc.perform(get("/orders/{id}", UUID.randomUUID())).andExpect(status().isNotFound());
	}

	@Test
	void savesAndRetrievesOrderById() {
		BigDecimal unitPrice = new BigDecimal("12.34");
		Order saved = orderRepository.saveAndFlush(new Order("TEST-PRODUCT", 2, unitPrice));
		UUID id = (UUID) entityManager.getEntityManagerFactory().getPersistenceUnitUtil().getIdentifier(saved);

		entityManager.clear();
		Order retrieved = orderRepository.findById(id).orElseThrow();

		assertThat(retrieved)
				.extracting("id", "productCode", "quantity", "unitPrice", "status")
				.containsExactly(id, "TEST-PRODUCT", 2, unitPrice, "CREATED");
	}
}

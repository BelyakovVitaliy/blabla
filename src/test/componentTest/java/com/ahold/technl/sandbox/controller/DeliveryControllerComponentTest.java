package com.ahold.technl.sandbox.controller;

import com.ahold.technl.sandbox.PostgresqlContainer;
import com.ahold.technl.sandbox.repository.DeliveryRepository;
import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.junit.jupiter.Container;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class DeliveryControllerComponentTest {


	@Container
	private static final PostgresqlContainer POSTGRESQL_CONTAINER = PostgresqlContainer.getInstance();
	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private DeliveryRepository deliveryRepository;

	@DynamicPropertySource
	static void datasourceProperties(DynamicPropertyRegistry registry) {
		registry.add("spring.datasource.url", POSTGRESQL_CONTAINER::getJdbcUrl);
		registry.add("spring.datasource.username", POSTGRESQL_CONTAINER::getUsername);
		registry.add("spring.datasource.password", POSTGRESQL_CONTAINER::getPassword);
	}

	@Test
	void shouldCreateDelivery() throws Exception {
		String response = mockMvc.perform(post("/deliveries").content(
						"""
										{
										   "vehicleId": "AHV-589",
										   "address": "Example street 15A",
										   "startedAt": "2023-10-09T12:45:34.678Z",
										   "status": "IN_PROGRESS"
										}
								"""
				).contentType(MediaType.APPLICATION_JSON))
				.andExpect(status().isOk())
				.andReturn().getResponse().getContentAsString();
		String deliveryId = JsonPath.read(response, "$.id");
		String vehicleId = JsonPath.read(response, "$.vehicleId");
		String address = JsonPath.read(response, "$.address");
		String startedAt = JsonPath.read(response, "$.startedAt");
		String finishedAt = JsonPath.read(response, "$.finishedAt");
		String status = JsonPath.read(response, "$.status");
		assertNotNull(deliveryId);
		assertEquals("AHV-589", vehicleId);
		assertEquals("Example street 15A", address);
		assertEquals("2023-10-09T12:45:34.678Z", startedAt);
		assertNull(finishedAt);
		assertEquals("IN_PROGRESS", status);

	}


}

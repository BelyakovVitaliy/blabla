package com.ahold.technl.sandbox.controller;

import com.ahold.technl.sandbox.openapi.model.CreateDeliveryRequest;
import com.ahold.technl.sandbox.service.v1.DeliveryServiceV1;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.OffsetDateTime;

@ExtendWith(MockitoExtension.class)
public class DeliveryControllerTest {

	@Mock
	private DeliveryServiceV1 deliveryServiceV1;

	@InjectMocks
	private DeliveryController deliveryController;

	@Test
	void shouldDelegateCallToDeliveryServiceV1() {
		CreateDeliveryRequest createDeliveryRequest = new CreateDeliveryRequest();
		createDeliveryRequest.setAddress("address");
		createDeliveryRequest.setVehicleId("19153fb7-d099-40a4-ab41-93e5deedab17");
		createDeliveryRequest.setStartedAt(OffsetDateTime.now());
		deliveryController.createDelivery(createDeliveryRequest);
		Mockito.verify(deliveryServiceV1, Mockito.times(1))
				.createDelivery(createDeliveryRequest);
	}
}

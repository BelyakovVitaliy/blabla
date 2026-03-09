package com.ahold.technl.sandbox.service;

import com.ahold.technl.sandbox.mapper.DeliveryDtoMapper;
import com.ahold.technl.sandbox.model.Delivery;
import com.ahold.technl.sandbox.openapi.model.CreateDeliveryRequest;
import com.ahold.technl.sandbox.openapi.model.CreateDeliveryResponse;
import com.ahold.technl.sandbox.service.v1.DeliveryServiceV1;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.OffsetDateTime;
import java.util.UUID;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class DeliveryServiceV1Test {

	@Mock
	private DeliveryDtoMapper deliveryDtoMapper;

	@Mock
	private DeliveryService deliveryService;

	@InjectMocks
	private DeliveryServiceV1 deliveryServiceV1;

	@Test
	void shouldMapRequestAndDelegateToDeliveryService() {
		UUID deliveryId = UUID.fromString("4aae4bc8-4207-4b2d-9f23-dbfc9a08edfe");
		String vehicle_id = "EV-3431";
		String address = "Amsterdam";
		OffsetDateTime startedAt = OffsetDateTime.now();
		Delivery delivery = Delivery.builder()
				.vehicleId(vehicle_id)
				.startedAt(startedAt)
				.address(address)
				.status(Delivery.DeliveryStatus.IN_PROGRESS)
				.build();
		CreateDeliveryResponse deliveryResponse = new CreateDeliveryResponse();
		deliveryResponse.setVehicleId(vehicle_id);
		deliveryResponse.setAddress(address);
		deliveryResponse.setStartedAt(startedAt);
		deliveryResponse.status(CreateDeliveryResponse.StatusEnum.IN_PROGRESS);
		deliveryResponse.id(deliveryId);
		CreateDeliveryRequest createDeliveryRequest = new CreateDeliveryRequest();
		createDeliveryRequest.setVehicleId(vehicle_id);
		createDeliveryRequest.setAddress(address);
		createDeliveryRequest.setStartedAt(startedAt);
		createDeliveryRequest.setStatus(CreateDeliveryRequest.StatusEnum.IN_PROGRESS);
		when(deliveryDtoMapper.mapCreateDeliveryRequestToDelivery(createDeliveryRequest))
				.thenReturn(delivery);
		when(deliveryDtoMapper.mapDeliveryToCreateDeliveryResponse(delivery)).thenReturn(deliveryResponse);
		deliveryServiceV1.createDelivery(createDeliveryRequest);
		verify(deliveryService).saveNewDelivery(delivery);
	}

}

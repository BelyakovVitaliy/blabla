package com.ahold.technl.sandbox.service;

import com.ahold.technl.sandbox.model.Delivery;
import com.ahold.technl.sandbox.repository.DeliveryRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Clock;
import java.time.OffsetDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class DeliveryServiceTest {

	@Mock
	private DeliveryRepository deliveryRepository;

	@Mock
	private Clock clock;

	@InjectMocks
	private DeliveryService deliveryService;

	@Test
	void shouldSaveInProgressDelivery() {
		UUID deliveryId = UUID.fromString("5964f6bd-57ec-4620-b1b7-d87f124bb1c3");
		String vehicle_id = "EV-3432";
		String address = "Roterdam";
		OffsetDateTime startedAt = OffsetDateTime.now();
		Delivery delivery = Delivery.builder()
				.vehicleId(vehicle_id)
				.startedAt(startedAt)
				.address(address)
				.status(Delivery.DeliveryStatus.IN_PROGRESS)
				.build();
		when(deliveryRepository.save(delivery)).then((a) -> {
			Delivery argument = a.getArgument(0, Delivery.class);
			argument.setId(deliveryId);
			return argument;
		});
		deliveryService.saveNewDelivery(delivery);
		assert delivery.getStatus() == Delivery.DeliveryStatus.IN_PROGRESS;
		assertEquals(deliveryId, delivery.getId());
		assertEquals(vehicle_id, delivery.getVehicleId());
		assertEquals(address, delivery.getAddress());
		assertEquals(startedAt, delivery.getStartedAt());
		assertNull(delivery.getFinishedAt());
	}

	@Test
	void shouldSaveDeliveredDelivery() {
		UUID deliveryId = UUID.fromString("0c9bdc18-1422-423f-80a4-c404be13eb97");
		String vehicle_id = "EV-3434";
		String address = "Roterdam";
		OffsetDateTime expectedFinishedAt = OffsetDateTime.now();
		OffsetDateTime startedAt = OffsetDateTime.now();
		Delivery delivery = Delivery.builder()
				.vehicleId(vehicle_id)
				.startedAt(startedAt)
				.address(address)
				.status(Delivery.DeliveryStatus.DELIVERED)
				.build();
		when(deliveryRepository.save(delivery)).then((a) -> {
			Delivery argument = a.getArgument(0, Delivery.class);
			argument.setId(deliveryId);
			return argument;
		});
		TestUtils.mockClock(clock, expectedFinishedAt);
		deliveryService.saveNewDelivery(delivery);
		assert delivery.getStatus() == Delivery.DeliveryStatus.DELIVERED;
		assertEquals(deliveryId, delivery.getId());
		assertEquals(vehicle_id, delivery.getVehicleId());
		assertEquals(address, delivery.getAddress());
		assertEquals(startedAt, delivery.getStartedAt());
		assertEquals(expectedFinishedAt, delivery.getFinishedAt());
	}
}

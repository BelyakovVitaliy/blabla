package com.ahold.technl.sandbox.service;

import com.ahold.technl.sandbox.model.Delivery;
import com.ahold.technl.sandbox.repository.DeliveryRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.OffsetDateTime;

@Slf4j
@Service
@AllArgsConstructor
public class DeliveryService {

	private final DeliveryRepository deliveryRepository;
	private final Clock clock;

	public void saveNewDelivery(Delivery delivery) {
		log.info("Saving delivery ...");
		setFinishedAt(delivery);
		deliveryRepository.save(delivery);
		log.info("Delivery has been saved. Id: {}", delivery.getId());
	}

	private void setFinishedAt(Delivery delivery) {
		if (Delivery.DeliveryStatus.DELIVERED == delivery.getStatus()) {
			delivery.setFinishedAt(OffsetDateTime.now(clock));
		}
	}
}

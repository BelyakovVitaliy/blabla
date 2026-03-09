package com.ahold.technl.sandbox.service.v1;

import com.ahold.technl.sandbox.mapper.DeliveryDtoMapper;
import com.ahold.technl.sandbox.model.Delivery;
import com.ahold.technl.sandbox.openapi.model.CreateDeliveryRequest;
import com.ahold.technl.sandbox.openapi.model.CreateDeliveryResponse;
import com.ahold.technl.sandbox.service.DeliveryService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class DeliveryServiceV1 {

	private final DeliveryDtoMapper deliveryDtoMapper;
	private final DeliveryService deliveryService;

	public CreateDeliveryResponse createDelivery(CreateDeliveryRequest createDeliveryRequest) {
		Delivery newDelivery = deliveryDtoMapper.mapCreateDeliveryRequestToDelivery(createDeliveryRequest);
		deliveryService.saveNewDelivery(newDelivery);
		return deliveryDtoMapper.mapDeliveryToCreateDeliveryResponse(newDelivery);
	}
}

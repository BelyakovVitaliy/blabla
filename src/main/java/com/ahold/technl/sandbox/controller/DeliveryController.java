package com.ahold.technl.sandbox.controller;

import com.ahold.technl.sandbox.openapi.DeliveriesApi;
import com.ahold.technl.sandbox.openapi.model.CreateDeliveryRequest;
import com.ahold.technl.sandbox.openapi.model.CreateDeliveryResponse;
import com.ahold.technl.sandbox.service.v1.DeliveryServiceV1;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class DeliveryController implements DeliveriesApi {

	private final DeliveryServiceV1 deliveryServiceV1;

	@Override
	public ResponseEntity<CreateDeliveryResponse> createDelivery(CreateDeliveryRequest createDeliveryRequest) {
		var createDeliveryResponse = deliveryServiceV1.createDelivery(createDeliveryRequest);
		return ResponseEntity.ok(createDeliveryResponse);
	}
}

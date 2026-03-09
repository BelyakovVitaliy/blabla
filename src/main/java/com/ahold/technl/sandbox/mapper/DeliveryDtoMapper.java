package com.ahold.technl.sandbox.mapper;

import com.ahold.technl.sandbox.model.Delivery;
import com.ahold.technl.sandbox.openapi.model.CreateDeliveryRequest;
import com.ahold.technl.sandbox.openapi.model.CreateDeliveryResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface DeliveryDtoMapper {

	@Mappings({
			@Mapping(source = "request.vehicleId", target = "vehicleId"),
			@Mapping(source = "request.address", target = "address"),
			@Mapping(source = "request.startedAt", target = "startedAt"),
			@Mapping(source = "request.status", target = "status"),
	})
	Delivery mapCreateDeliveryRequestToDelivery(CreateDeliveryRequest request);

	@Mappings({
			@Mapping(source = "delivery.id", target = "id"),
			@Mapping(source = "delivery.status", target = "status"),
			@Mapping(source = "delivery.address", target = "address"),
			@Mapping(source = "delivery.startedAt", target = "startedAt"),
			@Mapping(source = "delivery.finishedAt", target = "finishedAt"),
	})
	CreateDeliveryResponse mapDeliveryToCreateDeliveryResponse(Delivery delivery);
}

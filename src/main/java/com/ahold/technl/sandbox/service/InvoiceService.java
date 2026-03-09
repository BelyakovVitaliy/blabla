package com.ahold.technl.sandbox.service;

import com.ahold.technl.sandbox.dto.InvoiceApiRequest;
import com.ahold.technl.sandbox.dto.InvoiceApiResponse;
import com.ahold.technl.sandbox.dto.InvoiceSendCommandResponse;
import com.ahold.technl.sandbox.model.Delivery;
import com.ahold.technl.sandbox.repository.DeliveryRepository;
import com.ahold.technl.sandbox.service.client.InvoiceServiceApi;
import feign.FeignException;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.Stream;
@Slf4j
@Service
@AllArgsConstructor
public class InvoiceService {

	private static final String UNKNOWN_ERROR = "Unknown error";
	private static final String NOT_FOUND = "Not found";
	private final DeliveryRepository deliveryRepository;
	private final InvoiceServiceApi invoiceServiceApi;

	public List<InvoiceSendCommandResponse> sendInvoices(List<UUID> deliveryIds) {
		log.info("Sending invoices for {} deliveries", deliveryIds.size());
		List<Delivery> deliveries = deliveryRepository.findAllById(deliveryIds);
		log.info("Found {} deliveries", deliveries.size());
		Set<UUID> foundIds = deliveries.stream().map(Delivery::getId).collect(Collectors.toSet());
		Stream<InvoiceSendCommandResponse> notFoundDeliveries =
				deliveryIds.stream().filter(deliveryId -> !foundIds.contains(deliveryId))
						.map(deliveryId -> new InvoiceSendCommandResponse(deliveryId, null, NOT_FOUND));
		Stream<InvoiceSendCommandResponse> sentDeliveries = deliveries.stream().map(this::sendInvoice);
		return Stream.concat(notFoundDeliveries, sentDeliveries).collect(Collectors.toList());
	}

	private InvoiceSendCommandResponse sendInvoice(Delivery delivery) {
		log.info("Sending invoice for {}", delivery.getId());
		InvoiceApiResponse invoiceApiResponse;
		try {
			invoiceApiResponse = invoiceServiceApi.sendInvoice(new InvoiceApiRequest(
					delivery.getId(),
					delivery.getAddress()
			));
		} catch (FeignException e) {
			log.error("Error sending invoice", e);
			return new InvoiceSendCommandResponse(delivery.getId(), null, UNKNOWN_ERROR);
		}
		boolean success = invoiceApiResponse.sent() && invoiceApiResponse.id() != null;
		log.info("Sent invoice for {}, successful: {}", delivery.getId(), success);
		return new InvoiceSendCommandResponse(delivery.getId(), invoiceApiResponse.id(),
				success ? null : UNKNOWN_ERROR);
	}
}

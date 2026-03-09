package com.ahold.technl.sandbox.service;

import com.ahold.technl.sandbox.dto.InvoiceApiRequest;
import com.ahold.technl.sandbox.dto.InvoiceApiResponse;
import com.ahold.technl.sandbox.dto.InvoiceSendCommandResponse;
import com.ahold.technl.sandbox.model.Delivery;
import com.ahold.technl.sandbox.repository.DeliveryRepository;
import com.ahold.technl.sandbox.service.client.InvoiceServiceApi;
import feign.FeignException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class InvoiceServiceTest {

	@Mock
	private InvoiceServiceApi invoiceServiceApi;

	@Mock
	private DeliveryRepository deliveryRepository;

	@InjectMocks
	private InvoiceService invoiceService;


	@Test
	void shouldSendInvoicesRequestPositiveCase() {
		UUID deliveryId1 = UUID.fromString("88ba9ce6-20d4-4df5-b5f6-7f38f06dad60");
		UUID invoiceId1 = UUID.fromString("10c929c0-25b0-47c7-8207-aacea44f235c");
		UUID deliveryId2 = UUID.fromString("e34faedb-07e7-4d80-9fb0-5a8bb912c9d4");
		UUID invoiceId2 = UUID.fromString("57a7260a-2e85-40e9-869c-ca79ad6802fd");
		Delivery delivery1 = createDelivery(deliveryId1, "Amsterdam");
		Delivery delivery2 = createDelivery(deliveryId2, "Rotterdam");
		when(deliveryRepository.findAllById(List.of(deliveryId1, deliveryId2))).thenReturn(List.of(delivery1, delivery2));
		when(invoiceServiceApi.sendInvoice(new InvoiceApiRequest(delivery1.getId(), delivery1.getAddress()))).thenReturn(
				new InvoiceApiResponse(invoiceId1, true)
		);
		when(invoiceServiceApi.sendInvoice(new InvoiceApiRequest(delivery2.getId(), delivery2.getAddress()))).thenReturn(
				new InvoiceApiResponse(invoiceId2, true)
		);
		List<InvoiceSendCommandResponse> invoiceSendCommandResponses = invoiceService.sendInvoices(List.of(deliveryId1, deliveryId2));
		List<InvoiceSendCommandResponse> expected = List.of(
				new InvoiceSendCommandResponse(deliveryId1, invoiceId1, null),
				new InvoiceSendCommandResponse(deliveryId2, invoiceId2, null)
		);
		assertThat(invoiceSendCommandResponses).containsExactlyInAnyOrderElementsOf(expected);
	}

	@Test
	void shouldSendInvoicesRequestDeliveryNotFound() {
		UUID deliveryId1 = UUID.fromString("aa05996d-e675-4b33-bb53-4dd17faec9d2");
		UUID invoiceId1 = UUID.fromString("97a3e235-2e46-4524-962b-f0714cc00ee3");
		// not found delivery
		UUID deliveryId2 = UUID.fromString("5f324c4b-0495-4f27-bdc2-b44ed984c4f1");
		Delivery delivery1 = createDelivery(deliveryId1, "Amsterdam");
		when(deliveryRepository.findAllById(List.of(deliveryId1, deliveryId2))).thenReturn(List.of(delivery1));
		when(invoiceServiceApi.sendInvoice(new InvoiceApiRequest(delivery1.getId(), delivery1.getAddress()))).thenReturn(
				new InvoiceApiResponse(invoiceId1, true)
		);
		List<InvoiceSendCommandResponse> invoiceSendCommandResponses = invoiceService.sendInvoices(List.of(deliveryId1, deliveryId2));
		List<InvoiceSendCommandResponse> expected = List.of(
				new InvoiceSendCommandResponse(deliveryId1, invoiceId1, null),
				new InvoiceSendCommandResponse(deliveryId2, null, "Not found")
		);
		assertThat(invoiceSendCommandResponses).containsExactlyInAnyOrderElementsOf(expected);
	}

	@Test
	void shouldSendInvoicesRequestDeliverySendFailed() {
		UUID deliveryId1 = UUID.fromString("64a303fc-8229-4bbd-ab1b-6b30f2b0b09f");
		UUID invoiceId1 = UUID.fromString("d9060d23-08b4-4d8b-9195-5b5aef2aab23");
		// Failed invoice notification send
		UUID deliveryId2 = UUID.fromString("f18c0a7d-81d2-4c7b-9f9d-7c7792d3e661");
		Delivery delivery1 = createDelivery(deliveryId1, "Amsterdam");
		Delivery delivery2 = createDelivery(deliveryId2, "Rotterdam");
		when(deliveryRepository.findAllById(List.of(deliveryId1, deliveryId2))).thenReturn(List.of(delivery1, delivery2));
		when(invoiceServiceApi.sendInvoice(new InvoiceApiRequest(delivery1.getId(), delivery1.getAddress()))).thenReturn(
				new InvoiceApiResponse(invoiceId1, true)
		);
		when(invoiceServiceApi.sendInvoice(new InvoiceApiRequest(delivery2.getId(), delivery2.getAddress()))).thenThrow(
				FeignException.class
		);
		List<InvoiceSendCommandResponse> invoiceSendCommandResponses = invoiceService.sendInvoices(List.of(deliveryId1, deliveryId2));
		List<InvoiceSendCommandResponse> expected = List.of(
				new InvoiceSendCommandResponse(deliveryId1, invoiceId1, null),
				new InvoiceSendCommandResponse(deliveryId2, null, "Unknown error")
		);
		assertThat(invoiceSendCommandResponses).containsExactlyInAnyOrderElementsOf(expected);
	}

	private Delivery createDelivery(UUID deliveryId, String address) {
		return Delivery.builder()
				.id(deliveryId)
				.address(address)
				.build();
	}
}

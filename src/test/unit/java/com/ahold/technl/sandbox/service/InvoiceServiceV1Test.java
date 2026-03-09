package com.ahold.technl.sandbox.service;

import com.ahold.technl.sandbox.dto.InvoiceSendCommandResponse;
import com.ahold.technl.sandbox.openapi.model.SendInvoicesRequest;
import com.ahold.technl.sandbox.openapi.model.SendInvoicesResponseInner;
import com.ahold.technl.sandbox.service.v1.InvoiceServiceV1;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class InvoiceServiceV1Test {

	@Mock
	private InvoiceService invoiceService;

	@InjectMocks
	private InvoiceServiceV1 invoiceServiceV1;

	@Test
	void shouldDelegateCallToInvoiceServicePositiveCase() {
		UUID deliveryId1 = UUID.fromString("eb2cd2ff-cf46-45b8-9942-d9afb6549b99");
		UUID invoiceId1 = UUID.fromString("0c80371a-ea89-4ea2-b345-38ecf5941b96");
		UUID deliveryId2 = UUID.fromString("1df6215c-f8a7-4e01-a8ab-51f14ff7aab0");
		UUID invoiceId2 = UUID.fromString("07b07a3e-1405-4cc1-92df-bd2114b08595");
		List<UUID> deliveries = List.of(deliveryId1, deliveryId2);
		SendInvoicesRequest sendInvoicesRequest = new SendInvoicesRequest();
		sendInvoicesRequest.deliveryIds(deliveries);
		List<InvoiceSendCommandResponse> invoiceSendCommandResponses = List.of(
				new InvoiceSendCommandResponse(deliveryId1, invoiceId1, null),
				new InvoiceSendCommandResponse(deliveryId2, invoiceId2, null)
		);
		SendInvoicesResponseInner sendInvoicesResponseInner1 = new SendInvoicesResponseInner();
		sendInvoicesResponseInner1.setInvoiceId(invoiceId1);
		sendInvoicesResponseInner1.setDeliveryId(deliveryId1);
		SendInvoicesResponseInner sendInvoicesResponseInner2 = new SendInvoicesResponseInner();
		sendInvoicesResponseInner2.setInvoiceId(invoiceId2);
		sendInvoicesResponseInner2.setDeliveryId(deliveryId2);
		List<SendInvoicesResponseInner> expectedResult = List.of(sendInvoicesResponseInner1, sendInvoicesResponseInner2);
		when(invoiceService.sendInvoices(deliveries)).thenReturn(
				invoiceSendCommandResponses
		);
		List<SendInvoicesResponseInner> sendInvoicesResponse = invoiceServiceV1.sendInvoices(sendInvoicesRequest);
		assertEquals(expectedResult, sendInvoicesResponse);
	}

	@Test
	void shouldDelegateCallToInvoiceServiceNegativeCase() {
		// Success invoice generation
		UUID deliveryId1 = UUID.fromString("ea3b8cbe-b064-4d83-b71e-f8ca249bc024");
		UUID invoiceId1 = UUID.fromString("1eda41ad-68d0-4c79-8284-0f0bfd7009c0");

		// Fails invoice generation
		UUID deliveryId2 = UUID.fromString("1dcdef7c-a080-46da-8fa4-068ba034aa2f");
		List<UUID> deliveries = List.of(deliveryId1, deliveryId2);
		SendInvoicesRequest sendInvoicesRequest = new SendInvoicesRequest();
		sendInvoicesRequest.deliveryIds(deliveries);
		List<InvoiceSendCommandResponse> invoiceSendCommandResponses = List.of(
				new InvoiceSendCommandResponse(deliveryId1, invoiceId1, null)
		);
		SendInvoicesResponseInner sendInvoicesResponseInner1 = new SendInvoicesResponseInner();
		sendInvoicesResponseInner1.setInvoiceId(invoiceId1);
		sendInvoicesResponseInner1.setDeliveryId(deliveryId1);
		List<SendInvoicesResponseInner> expectedResult = List.of(sendInvoicesResponseInner1);
		when(invoiceService.sendInvoices(deliveries)).thenReturn(
				invoiceSendCommandResponses
		);
		List<SendInvoicesResponseInner> sendInvoicesResponse = invoiceServiceV1.sendInvoices(sendInvoicesRequest);
		assertEquals(expectedResult, sendInvoicesResponse);
	}
}

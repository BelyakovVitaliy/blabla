package com.ahold.technl.sandbox.controller;

import com.ahold.technl.sandbox.openapi.model.SendInvoicesRequest;
import com.ahold.technl.sandbox.openapi.model.SendInvoicesResponseInner;
import com.ahold.technl.sandbox.service.v1.InvoiceServiceV1;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class InvoiceControllerTest {

	@Mock
	private InvoiceServiceV1 invoiceServiceV1;

	@InjectMocks
	private InvoiceController invoiceController;

	@Test
	void shouldDelegateCallToInvoiceServiceV1() {
		UUID deliveryId1 = UUID.fromString("4a375c7e-ea31-4a38-aebb-bcf704800b68");
		UUID invoiceId1 = UUID.fromString("bc5532d2-f1f5-42e4-a89e-049a8b81d84d");
		SendInvoicesResponseInner deliveryId1Response = new SendInvoicesResponseInner();
		deliveryId1Response.setDeliveryId(deliveryId1);
		deliveryId1Response.setInvoiceId(invoiceId1);
		UUID deliveryId2 = UUID.fromString("f9d29f9c-244a-47ce-a011-abf4831666d1");
		UUID invoiceId2 = UUID.fromString("da12d914-8185-4007-abb9-66d03ec523ef");
		SendInvoicesResponseInner deliveryId2Response = new SendInvoicesResponseInner();
		deliveryId2Response.setDeliveryId(deliveryId2);
		deliveryId2Response.setInvoiceId(invoiceId2);
		SendInvoicesRequest sendInvoiceRequest = new SendInvoicesRequest();
		sendInvoiceRequest.deliveryIds(List.of(deliveryId1, deliveryId2));

		when(invoiceServiceV1.sendInvoices(sendInvoiceRequest)).thenReturn(List.of(deliveryId1Response, deliveryId2Response));
		ResponseEntity<List<SendInvoicesResponseInner>> sendInvoicesResponse = invoiceController.sendInvoices(sendInvoiceRequest);
		verify(invoiceServiceV1).sendInvoices(sendInvoiceRequest);
		assertEquals(HttpStatus.OK, sendInvoicesResponse.getStatusCode());
		assertEquals(List.of(deliveryId1Response, deliveryId2Response), sendInvoicesResponse.getBody());
	}
}

package com.ahold.technl.sandbox.service.v1;

import com.ahold.technl.sandbox.dto.InvoiceSendCommandResponse;
import com.ahold.technl.sandbox.openapi.model.SendInvoicesRequest;
import com.ahold.technl.sandbox.openapi.model.SendInvoicesResponseInner;
import com.ahold.technl.sandbox.service.InvoiceService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
public class InvoiceServiceV1 {

	private final InvoiceService invoiceService;

	public List<SendInvoicesResponseInner> sendInvoices(SendInvoicesRequest sendInvoicesRequest) {
		List<InvoiceSendCommandResponse> invoiceSendCommandResponses = invoiceService.sendInvoices(sendInvoicesRequest.getDeliveryIds());
		return invoiceSendCommandResponses.stream()
				.peek(resp -> {
					if (resp.invoiceId() == null) {
						log.error("Sending invoice for delivery {} failed. Reason: {}", resp.deliveryId(), resp.reason());
					}
				})
				.filter(resp -> resp.invoiceId() != null)
				.map(resp -> {
					SendInvoicesResponseInner sendInvoicesResponseInner = new SendInvoicesResponseInner();
					sendInvoicesResponseInner.setDeliveryId(resp.deliveryId());
					sendInvoicesResponseInner.setInvoiceId(resp.invoiceId());
					return sendInvoicesResponseInner;
				}).toList();
	}
}

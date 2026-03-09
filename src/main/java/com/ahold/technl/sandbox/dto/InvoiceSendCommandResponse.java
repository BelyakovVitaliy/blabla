package com.ahold.technl.sandbox.dto;

import java.util.UUID;

public record InvoiceSendCommandResponse(
		UUID deliveryId,
		UUID invoiceId,
		String reason
) {
	InvoiceSendCommandResponse(UUID deliveryId, UUID invoiceId) {
		this(deliveryId, invoiceId, null);
	}

}

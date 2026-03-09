package com.ahold.technl.sandbox.service.client;

import java.util.UUID;

public record SendInvoiceRequest(
		UUID deliveryId,
		String address
) {
}

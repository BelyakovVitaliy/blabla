package com.ahold.technl.sandbox.dto;

import java.util.UUID;

public record InvoiceApiRequest(
		UUID deliveryId,
		String address
) {
}

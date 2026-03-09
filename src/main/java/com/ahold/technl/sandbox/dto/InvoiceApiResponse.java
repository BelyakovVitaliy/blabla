package com.ahold.technl.sandbox.dto;

import java.util.UUID;

public record InvoiceApiResponse(
		UUID id,
		boolean sent
) {
}

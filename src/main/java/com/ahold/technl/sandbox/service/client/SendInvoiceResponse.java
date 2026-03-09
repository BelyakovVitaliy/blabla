package com.ahold.technl.sandbox.service.client;

import java.util.UUID;

public record SendInvoiceResponse(UUID id, boolean sent) {
}

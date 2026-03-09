package com.ahold.technl.sandbox.controller;

import com.ahold.technl.sandbox.openapi.InvoicesApi;
import com.ahold.technl.sandbox.openapi.model.SendInvoicesRequest;
import com.ahold.technl.sandbox.openapi.model.SendInvoicesResponseInner;
import com.ahold.technl.sandbox.service.v1.InvoiceServiceV1;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class InvoiceController implements InvoicesApi {

	private final InvoiceServiceV1 invoiceServiceV1;

	@Override
	public ResponseEntity<List<SendInvoicesResponseInner>> sendInvoices(SendInvoicesRequest sendInvoicesRequest) {
		return ResponseEntity.ok(invoiceServiceV1.sendInvoices(sendInvoicesRequest));
	}
}

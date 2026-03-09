package com.ahold.technl.sandbox.service.client;

import com.ahold.technl.sandbox.dto.InvoiceApiRequest;
import com.ahold.technl.sandbox.dto.InvoiceApiResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;


@FeignClient(name = "invoice-client", url = "${invoice-service.url}")
public interface InvoiceServiceApi {

	@PostMapping(value = "/v1/invoices")
	InvoiceApiResponse sendInvoice(InvoiceApiRequest request);
}

package com.ahold.technl.sandbox.controller

import com.ahold.technl.sandbox.openapi.InvoicesApi
import com.ahold.technl.sandbox.openapi.model.SendInvoicesRequest
import com.ahold.technl.sandbox.openapi.model.SendInvoicesResponseInner
import org.springframework.http.ResponseEntity

class InvoiceController: InvoicesApi {

    override fun sendInvoices(sendInvoicesRequest: SendInvoicesRequest): ResponseEntity<MutableList<SendInvoicesResponseInner>> {
        return super.sendInvoices(sendInvoicesRequest)
    }
}

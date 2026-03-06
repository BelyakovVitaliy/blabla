package com.ahold.technl.sandbox.controller

import com.ahold.technl.sandbox.openapi.DeliveriesApi
import com.ahold.technl.sandbox.openapi.model.*
import org.springframework.http.ResponseEntity

class DeliveryController : DeliveriesApi {

    override fun createDelivery(createDeliveryRequest: CreateDeliveryRequest): ResponseEntity<CreateDeliveryResponse> {
        return super.createDelivery(createDeliveryRequest)
    }
}

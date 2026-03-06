package com.ahold.technl.sandbox.controller

import com.ahold.technl.sandbox.openapi.AnalyticsApi
import com.ahold.technl.sandbox.openapi.model.BusinessSummary
import org.springframework.http.ResponseEntity

class SummaryController: AnalyticsApi {

    override fun getBusinessSummary(): ResponseEntity<BusinessSummary> {
        return super.getBusinessSummary()
    }
}

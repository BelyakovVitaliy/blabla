package com.ahold.technl.sandbox.controller;

import com.ahold.technl.sandbox.openapi.AnalyticsApi;
import com.ahold.technl.sandbox.openapi.model.BusinessSummary;
import com.ahold.technl.sandbox.service.v1.SummaryServiceV1;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class SummaryController implements AnalyticsApi {

	private SummaryServiceV1 summaryServiceV1;

	@Override
	public ResponseEntity<BusinessSummary> getBusinessSummary() {
		return ResponseEntity.ok().body(summaryServiceV1.getBusinessSummary());
	}
}

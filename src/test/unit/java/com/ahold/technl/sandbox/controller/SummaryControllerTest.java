package com.ahold.technl.sandbox.controller;

import com.ahold.technl.sandbox.openapi.model.BusinessSummary;
import com.ahold.technl.sandbox.service.v1.SummaryServiceV1;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SummaryControllerTest {

	@Mock
	private SummaryServiceV1 summaryServiceV1;

	@InjectMocks
	private SummaryController summaryController;

	@Test
	void shouldDelegateCallToSummaryServiceV1() {
		BusinessSummary expected = new BusinessSummary();
		expected.setDeliveries(2);
		expected.setAverageMinutesBetweenDeliveryStart(2);
		when(summaryServiceV1.getBusinessSummary()).thenReturn(expected);
		ResponseEntity<BusinessSummary> businessSummary = summaryController.getBusinessSummary();
		assertEquals(HttpStatus.OK, businessSummary.getStatusCode());
		assertEquals(expected, businessSummary.getBody());

	}
}

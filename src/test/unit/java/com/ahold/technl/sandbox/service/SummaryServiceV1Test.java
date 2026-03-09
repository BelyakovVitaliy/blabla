package com.ahold.technl.sandbox.service;

import com.ahold.technl.sandbox.dto.BusinessSummaryDto;
import com.ahold.technl.sandbox.openapi.model.BusinessSummary;
import com.ahold.technl.sandbox.service.v1.BusinessSummaryService;
import com.ahold.technl.sandbox.service.v1.SummaryServiceV1;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Clock;
import java.time.OffsetDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SummaryServiceV1Test {

	@Mock
	private BusinessSummaryService businessSummaryService;
	@Mock
	private Clock clock;

	@InjectMocks
	private SummaryServiceV1 summaryService;

	@Test
	void shouldDelegateCallToBusinessSummaryService() {
		TestUtils.mockClock(clock, OffsetDateTime.now());
		BusinessSummaryDto businessSummaryDto = new BusinessSummaryDto(2, 3);
		when(businessSummaryService.getSummaryForDay(OffsetDateTime.now(clock).minusDays(1))).thenReturn(businessSummaryDto);
		BusinessSummary businessSummary = summaryService.getBusinessSummary();
		assertEquals(businessSummary.getDeliveries(), businessSummaryDto.amount());
		assertEquals(businessSummary.getAverageMinutesBetweenDeliveryStart(), businessSummaryDto.averageDuration());
	}

}

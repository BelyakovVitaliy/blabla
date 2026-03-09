package com.ahold.technl.sandbox.service.v1;

import com.ahold.technl.sandbox.dto.BusinessSummaryDto;
import com.ahold.technl.sandbox.openapi.model.BusinessSummary;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.OffsetDateTime;

@Service
@AllArgsConstructor
public class SummaryServiceV1 {

	private final Clock clock;

	private final BusinessSummaryService businessSummaryService;

	public BusinessSummary getBusinessSummary() {
		BusinessSummaryDto summaryForDay = businessSummaryService.getSummaryForDay(OffsetDateTime.now(clock).minusDays(1));
		BusinessSummary businessSummary = new BusinessSummary();
		businessSummary.setDeliveries(summaryForDay.amount());
		businessSummary.setAverageMinutesBetweenDeliveryStart(summaryForDay.averageDuration());
		return businessSummary;

	}
}

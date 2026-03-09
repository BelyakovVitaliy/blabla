package com.ahold.technl.sandbox.service;

import com.ahold.technl.sandbox.dto.BusinessSummaryDto;
import com.ahold.technl.sandbox.model.Delivery;
import com.ahold.technl.sandbox.repository.DeliveryRepository;
import com.ahold.technl.sandbox.service.v1.BusinessSummaryService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.OffsetDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class BusinessSummaryServiceTest {

	@Mock
	private DeliveryRepository deliveryRepository;

	@InjectMocks
	private BusinessSummaryService businessSummaryService;

	@Test
	void shouldReturnSummary() {
		OffsetDateTime baseDate = OffsetDateTime.parse("2026-03-09T10:00:00+01:00");
		OffsetDateTime after = OffsetDateTime.parse("2026-03-09T00:00:00+01:00");
		OffsetDateTime before = OffsetDateTime.parse("2026-03-10T00:00+01:00");
		Delivery delivery1 = Delivery.builder()
				.startedAt(OffsetDateTime.parse("2026-03-09T01:00:00+01:00"))
				.build();
		Delivery delivery2 = Delivery.builder()
				.startedAt(OffsetDateTime.parse("2026-03-09T03:00:00+01:00"))
				.build();
		Delivery delivery3 = Delivery.builder()
				.startedAt(OffsetDateTime.parse("2026-03-09T09:00:00+01:00"))
				.build();
		when(deliveryRepository.findByStartedAtBetweenOrderByStartedAt(after, before))
				.thenReturn(List.of(delivery1, delivery2, delivery3));
		BusinessSummaryDto summaryForDay = businessSummaryService.getSummaryForDay(baseDate);
		assertEquals(3, summaryForDay.amount());
		assertEquals(240, summaryForDay.averageDuration());
	}
}

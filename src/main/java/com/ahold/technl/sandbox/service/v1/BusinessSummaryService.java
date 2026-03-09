package com.ahold.technl.sandbox.service.v1;

import com.ahold.technl.sandbox.dto.BusinessSummaryDto;
import com.ahold.technl.sandbox.model.Delivery;
import com.ahold.technl.sandbox.repository.DeliveryRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Arrays;
import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
public class BusinessSummaryService {

	private DeliveryRepository deliveryRepository;

	public BusinessSummaryDto getSummaryForDay(OffsetDateTime date) {
		LocalDate localDate = date.toLocalDate();
		log.info("Getting summary for day {}", localDate);
		ZoneOffset offset = date.getOffset();
		List<Delivery> deliveries = deliveryRepository.findByStartedAtBetweenOrderByStartedAt(
				localDate.atStartOfDay().atOffset(offset),
				localDate.plusDays(1).atStartOfDay().atOffset(offset)
		);
		log.info("Found {} deliveries for day {}", deliveries.size(), localDate);
		double[] durations = new double[deliveries.size() - 1];
		for (int i = 0; i < deliveries.size() - 1; i++) {
			OffsetDateTime start1 = deliveries.get(i).getStartedAt();
			OffsetDateTime start2 = deliveries.get(i + 1).getStartedAt();
			durations[i] = Duration.between(start1, start2).toMinutes();
		}
		double averageDuration = Arrays.stream(durations)
				.average()
				.orElse(0.0);
		log.info("Business summary calculation completed for day {}", localDate);
		return new BusinessSummaryDto(deliveries.size(), (int) averageDuration);
	}
}

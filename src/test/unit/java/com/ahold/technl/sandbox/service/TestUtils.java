package com.ahold.technl.sandbox.service;

import lombok.experimental.UtilityClass;

import java.time.Clock;
import java.time.OffsetDateTime;
import java.time.ZoneId;

import static org.mockito.Mockito.when;

@UtilityClass
public class TestUtils {

	public void mockClock(Clock clock, OffsetDateTime offsetDateTime) {
		when(clock.instant()).thenReturn(offsetDateTime.toInstant());
		when(clock.getZone()).thenReturn(ZoneId.systemDefault());
	}
}

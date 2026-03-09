package com.ahold.technl.sandbox.configuration;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.time.Clock;

@Configuration
@EnableFeignClients(value = "com.ahold.technl.sandbox.service.client")
@EnableJpaRepositories(value = "com.ahold.technl.sandbox.repository")
public class ServiceConfiguration {

	@Bean
	Clock clock() {
		return Clock.systemUTC();
	}
}

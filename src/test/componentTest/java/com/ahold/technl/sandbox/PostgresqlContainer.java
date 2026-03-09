package com.ahold.technl.sandbox;

import org.testcontainers.containers.PostgreSQLContainer;

public class PostgresqlContainer extends PostgreSQLContainer<PostgresqlContainer> {

	private static PostgresqlContainer container;

	public PostgresqlContainer() {
		super("postgres:14.4");
	}

	public static PostgresqlContainer getInstance() {
		container = create();
		container.start();
		return container;
	}

	private static PostgresqlContainer create() {
		if (container != null) {
			return container;
		}
		return new PostgresqlContainer()
				.withDatabaseName("delivery")
				.withUsername("postgres")
				.withPassword("postgres")
				.withReuse(true);
	}
}

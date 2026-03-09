package com.ahold.technl.sandbox.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.OffsetDateTime;
import java.util.UUID;

@Data
@Entity
@Table(name = "delivery")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Delivery implements Serializable {

	@Serial
	private static final long serialVersionUID = -5063202656731478378L;

	@Id
	@GeneratedValue
	@Column(name = "id", nullable = false, updatable = false)
	private UUID id;

	@Column(nullable = false)
	private String vehicleId;

	@Column(nullable = false)
	private String address;

	@Column(name = "started_at")
	private OffsetDateTime startedAt;

	@Column(name = "finished_at")
	private OffsetDateTime finishedAt;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private DeliveryStatus status = DeliveryStatus.IN_PROGRESS;

	public enum DeliveryStatus {
		IN_PROGRESS,
		DELIVERED
	}

}

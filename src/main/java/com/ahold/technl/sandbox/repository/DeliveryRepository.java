package com.ahold.technl.sandbox.repository;

import com.ahold.technl.sandbox.model.Delivery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface DeliveryRepository extends JpaRepository<Delivery, UUID> {

	List<Delivery> findByStartedAtBetweenOrderByStartedAt(OffsetDateTime after, OffsetDateTime before);
}

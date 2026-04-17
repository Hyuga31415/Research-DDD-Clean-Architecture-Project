package com.example.researchdddcleanarchitecture.infrastructure.persistence.repository;

import com.example.researchdddcleanarchitecture.infrastructure.persistence.entity.OrderJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface SpringDataOrderRepository extends JpaRepository<OrderJpaEntity, UUID> {
}

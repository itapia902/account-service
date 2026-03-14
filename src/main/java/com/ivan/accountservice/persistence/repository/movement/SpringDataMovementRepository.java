package com.ivan.accountservice.persistence.repository.movement;

import com.ivan.accountservice.persistence.entity.MovementEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;

public interface SpringDataMovementRepository extends JpaRepository<MovementEntity, UUID>, JpaSpecificationExecutor<MovementEntity> {
}
package com.microservice.inventory_service.Repository;

import com.microservice.inventory_service.Entity.InventoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface InventoryRepository extends JpaRepository<InventoryEntity,Long> {
    Optional<InventoryEntity> findByProductId(Long productId);
}

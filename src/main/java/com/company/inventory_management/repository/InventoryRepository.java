package com.company.inventory_management.repository;

import com.company.inventory_management.entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InventoryRepository extends
        JpaRepository<Inventory, Long>,
        JpaSpecificationExecutor<Inventory> {

    Optional<Inventory> findByProductIdAndWarehouseId(
            Long productId,
            Long warehouseId);

    List<Inventory> findAllByProductId(
            Long productId);

    List<Inventory> findAllByWarehouseId(
            Long warehouseId);

    List<Inventory> findByProductIdAndWarehouseIdIn(
            Long productId,
            List<Long> warehouseIds);

    boolean existsByProductIdAndWarehouseId(
            Long productId,
            Long warehouseId);

}
package com.company.inventory_management.repository;

import com.company.inventory_management.entity.Warehouse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WarehouseRepository
        extends JpaRepository<Warehouse, Long> {

    boolean existsByWarehouseCodeAndIsDeletedFalse(
            String warehouseCode);

    Optional<Warehouse> findByWarehouseCodeAndIsDeletedFalse(
            String warehouseCode);

    Optional<Warehouse> findByIdAndIsDeletedFalse(
            Long id);

    List<Warehouse> findAllByIsDeletedFalse();

}
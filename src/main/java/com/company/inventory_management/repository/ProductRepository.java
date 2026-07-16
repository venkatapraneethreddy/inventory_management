package com.company.inventory_management.repository;

import com.company.inventory_management.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends
        JpaRepository<Product, Long>,
        JpaSpecificationExecutor<Product> {

    boolean existsByProductCodeAndIsDeletedFalse(String productCode);

    Optional<Product> findByProductCodeAndIsDeletedFalse(String productCode);

    Optional<Product> findByIdAndIsDeletedFalse(Long id);

    List<Product> findAllByIsDeletedFalse();
}
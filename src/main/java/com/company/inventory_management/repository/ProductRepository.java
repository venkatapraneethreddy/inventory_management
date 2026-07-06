package com.company.inventory_management.repository;


import com.company.inventory_management.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductRepository extends
        JpaRepository<Product, Long>,
        JpaSpecificationExecutor<Product> {

    boolean existsByProductCode(String productCode);
    Optional<Product> findByProductCode(String productCode);
    Optional<Product> findByIdAndIsDeletedFalse(Long id);

}

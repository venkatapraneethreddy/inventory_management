package com.company.inventory_management.entity;

import com.company.inventory_management.enums.ProductStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name="products",
        indexes = {
                @Index(name="idx_category", columnList="category"),
                @Index(name="idx_brand", columnList="brand"),
                @Index(name="idx_status", columnList="status"),
                @Index(name="idx_warehouse", columnList="warehouse_location")
        },
        uniqueConstraints = {
        @UniqueConstraint(
                name="uk_product_code",
                columnNames = "product_code"
        )
        })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "product_code",
            nullable = false,
            unique = true,
            updatable = false)
    private String productCode;

    @Column(nullable = false)
    private String productName;


    private String category;

    private String brand;

    @Column(length = 1000)
    private String description;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal purchasePrice;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal sellingPrice;

    @Column(nullable = false)
    private Integer availableQuantity;

    @Column(name = "warehouse_location", nullable = false)
    private String warehouseLocation;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProductStatus status;

    @Builder.Default
    @Column(nullable = false)
    private Boolean isDeleted=false;
}

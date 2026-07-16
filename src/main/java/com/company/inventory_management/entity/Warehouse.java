package com.company.inventory_management.entity;

import com.company.inventory_management.enums.WarehouseStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(
        name = "warehouses",
        indexes = {
                @Index(name = "idx_warehouse_code", columnList = "warehouse_code"),
                @Index(name = "idx_warehouse_status", columnList = "status")
        },
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_warehouse_code",
                        columnNames = "warehouse_code"
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(callSuper = true)
public class Warehouse extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(
            name = "warehouse_code",
            nullable = false,
            updatable = false,
            length = 50
    )
    private String warehouseCode;

    @Column(
            name = "warehouse_name",
            nullable = false,
            length = 255
    )
    private String warehouseName;

    @Column(length = 500)
    private String address;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private WarehouseStatus status;

    @Builder.Default
    @Column(nullable = false)
    private Boolean isDeleted = false;

    @Builder.Default
    @OneToMany(
            mappedBy = "warehouse",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<Inventory> inventories = new ArrayList<>();
}
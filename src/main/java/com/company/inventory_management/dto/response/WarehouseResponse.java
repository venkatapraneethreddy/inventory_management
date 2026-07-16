package com.company.inventory_management.dto.response;

import com.company.inventory_management.enums.WarehouseStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WarehouseResponse {

    private Long id;

    private String warehouseCode;

    private String warehouseName;

    private String address;

    private WarehouseStatus status;

    private LocalDateTime createdDate;

    private LocalDateTime lastModifiedDate;
}
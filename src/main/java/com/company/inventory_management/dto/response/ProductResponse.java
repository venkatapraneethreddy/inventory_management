package com.company.inventory_management.dto.response;

import com.company.inventory_management.enums.ProductStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductResponse {

    private Long id;
    private String productCode;
    private String productName;
    private String category;
    private String brand;
    private String description;
    private BigDecimal purchasePrice;
    private BigDecimal sellingPrice;
    private Integer availableQuantity;
    private String warehouseLocation;
    private ProductStatus status;
    private LocalDateTime createDate;
    private LocalDateTime lastModifiedDate;
}

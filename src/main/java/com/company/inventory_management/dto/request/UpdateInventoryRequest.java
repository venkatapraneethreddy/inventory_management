package com.company.inventory_management.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UpdateInventoryRequest {

    @NotNull
    private Long warehouseId;

    @NotNull
    @PositiveOrZero
    private Integer quantity;
}

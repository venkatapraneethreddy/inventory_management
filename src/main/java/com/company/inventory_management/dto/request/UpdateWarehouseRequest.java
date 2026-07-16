package com.company.inventory_management.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateWarehouseRequest {

    @NotBlank
    @Size(max = 255)
    private String warehouseName;

    @Size(max = 500)
    private String address;
}
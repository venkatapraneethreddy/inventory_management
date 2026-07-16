package com.company.inventory_management.dto.request;

import com.company.inventory_management.enums.ProductStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UpdateStatusRequest {

    @NotNull(message = "Status is required")
    private ProductStatus status;
}

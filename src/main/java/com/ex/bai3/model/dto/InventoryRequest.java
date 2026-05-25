package com.ex.bai3.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class InventoryRequest {

    @NotBlank(message = "SKU không được để trống")
    private String sku;

    @NotNull(message = "Quantity không được null")
    @Min(value = 1, message = "Quantity phải > 0")
    private Long quantity;

    @NotNull(message = "keeperId không được null")
    private Long keeperId;
}

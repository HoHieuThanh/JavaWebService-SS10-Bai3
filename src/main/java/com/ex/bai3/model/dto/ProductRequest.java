package com.ex.bai3.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProductRequest {

    @NotBlank(message = "Tên không được để trống")
    private String name;

    @Min(value = 0, message = "Số lượng phải >= 0")
    private Long quantity;

    @NotBlank(message = "SKU không được để trống")
    private String sku;
}

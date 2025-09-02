package com.example.ecommerce.api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProductRequest {
    @NotBlank private String name;
    @NotBlank private String category;
    private String brand;
    private String description;
    private String imageUrl;
    @NotNull @Min(0) private Double price;
    @NotNull @Min(0) private Integer stock;
}

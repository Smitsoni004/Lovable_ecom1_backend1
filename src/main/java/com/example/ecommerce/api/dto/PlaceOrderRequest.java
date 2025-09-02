package com.example.ecommerce.api.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PlaceOrderRequest {
    @NotBlank private String shippingAddress;
    private String paymentId;
}

package com.example.ecommerce.api.dto;

import lombok.Data;

@Data
public class AuthResponse {
	private final String token;
	private final String name;
	private final String email;
}
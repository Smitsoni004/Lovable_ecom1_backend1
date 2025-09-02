package com.example.ecommerce.api;

import com.example.ecommerce.api.dto.AuthResponse;
import com.example.ecommerce.api.dto.LoginRequest;
import com.example.ecommerce.api.dto.RegisterRequest;
import com.example.ecommerce.security.UserDetailsImpl;
import com.example.ecommerce.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
	private final AuthService authService;

	@PostMapping("/register")
	public ResponseEntity<AuthResponse> register(@Validated @RequestBody RegisterRequest req) {
		String token = authService.register(req.getName(), req.getEmail(), req.getPassword());
		return ResponseEntity.ok(new AuthResponse(token, req.getName(), req.getEmail()));
	}

	@PostMapping("/login")
	public ResponseEntity<AuthResponse> login(@Validated @RequestBody LoginRequest req) {
		String token = authService.login(req.getEmail(), req.getPassword());
		return ResponseEntity.ok(new AuthResponse(token, null, req.getEmail()));
	}

	@GetMapping("/me")
	public Object me(@AuthenticationPrincipal UserDetailsImpl user) {
		return user != null ? user.getUser() : null;
	}
}

package com.example.springkeycloakexample.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1")
public class demoController {

	@GetMapping
	public ResponseEntity<String> hello(Authentication authentication) {
		String roles = authentication.getAuthorities().stream()
					.map(GrantedAuthority::getAuthority)
					.collect(Collectors.joining(", "));

		return ResponseEntity.ok("Hello! Your roles are: " + roles);
	}

	@GetMapping("/user")
	@PreAuthorize("hasRole('role_user')")
	public ResponseEntity<String> helloUser() {
		return ResponseEntity.ok("Hello From User!");
	}

	@GetMapping("/admin")
	@PreAuthorize("hasRole('role_admin')")
	public ResponseEntity<String> helloAdmin() {
		return ResponseEntity.ok("Hello From Admin!");
	}
}
package com.example.springkeycloakexample.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.ui.Model;
import java.util.stream.Collectors;

/**
 * handles web requests related to the home and menu pages of the food ordering application.
 */

@Controller
public class demoController {

	/**
	 * Maps the root URL ("/") to the home page.
	 *
	 * @return the name of the view to render for the home page
	 */
	@GetMapping("/")
	public String home() {
		return "home";
	}

	/**
	 * Maps the "/menu" URL to the menu page and sets the authenticated user's username in the model.
	 *
	 * @param user  the authenticated OIDC (OpenID Connect) user
	 * @param model Model object for passing data to the view
	 * @return the name of the view to render for the menu page, or redirects to home if user is not authenticated
	 */
	@GetMapping("/menu")
	public String menu(@AuthenticationPrincipal OidcUser user, Model model) {
		if (user != null) {
			model.addAttribute("username", user.getPreferredUsername());
		} else {
			return "redirect:/";  // Redirect to home if not authenticated
		}
		return "menu";
	}

	@GetMapping("/hello")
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
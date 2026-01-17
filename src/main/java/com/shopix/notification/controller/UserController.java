package com.shopix.notification.controller;

import com.shopix.notification.dto.CustomerDetails;
import com.shopix.notification.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {
	private final UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}

	@GetMapping("/by-keycloak/{keycloakId}")
	public CustomerDetails getByKeycloakId(@PathVariable String keycloakId) {
		return userService.getCustomerByKeycloakId(keycloakId);
	}
}

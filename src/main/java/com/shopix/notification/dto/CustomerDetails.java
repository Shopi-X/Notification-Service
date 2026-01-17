package com.shopix.notification.dto;

public record CustomerDetails(
		String id,
		String keycloakId,
		String firstName,
		String lastName,
		String email,
		boolean seller
) {}

package com.shopix.notification.service;

import com.shopix.notification.dto.CustomerDetails;

public interface UserService {
	CustomerDetails getCustomerByKeycloakId(String keycloakId);
}

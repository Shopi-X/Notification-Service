package com.shopix.notification.client;

import com.shopix.notification.dto.CustomerDetails;

public interface UserClient {
	CustomerDetails getCustomerByKeycloakId(String keycloakId);
}

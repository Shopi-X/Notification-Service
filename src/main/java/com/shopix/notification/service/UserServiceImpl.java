package com.shopix.notification.service;

import com.shopix.notification.client.UserClient;
import com.shopix.notification.dto.CustomerDetails;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
	private final UserClient userClient;

	public UserServiceImpl(UserClient userClient) {
		this.userClient = userClient;
	}

	@Override
	public CustomerDetails getCustomerByKeycloakId(String keycloakId) {
		return userClient.getCustomerByKeycloakId(keycloakId);
	}
}

package com.shopix.notification.client;

import com.shopix.notification.dto.CustomerDetails;
import com.shopix.user.grpc.GetUserByKeycloakIdRequest;
import com.shopix.user.grpc.UserGrpcServiceGrpc;
import com.shopix.user.grpc.UserResponse;
import org.springframework.stereotype.Service;

@Service
public class UserGrpcClient implements UserClient {
	private final UserGrpcServiceGrpc.UserGrpcServiceBlockingStub userStub;

	public UserGrpcClient(UserGrpcServiceGrpc.UserGrpcServiceBlockingStub userStub) {
		this.userStub = userStub;
	}

	@Override
	public CustomerDetails getCustomerByKeycloakId(String keycloakId) {
		if (keycloakId == null || keycloakId.isBlank()) {
			throw new IllegalArgumentException("Keycloak id is required.");
		}

		UserResponse response = userStub.getUserByKeycloakId(
				GetUserByKeycloakIdRequest.newBuilder().setKeycloakId(keycloakId).build()
		);

		return new CustomerDetails(
				response.getId(),
				response.getKeycloakId(),
				response.getFirstName(),
				response.getLastName(),
				response.getEmail(),
				response.getIsSeller()
		);
	}
}

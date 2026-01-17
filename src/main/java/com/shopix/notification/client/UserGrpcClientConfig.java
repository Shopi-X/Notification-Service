package com.shopix.notification.client;

import com.shopix.user.grpc.UserGrpcServiceGrpc;
import io.grpc.Channel;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UserGrpcClientConfig {
	@Bean
	public UserGrpcServiceGrpc.UserGrpcServiceBlockingStub userGrpcServiceBlockingStub(
			@GrpcClient("user-service") Channel channel
	) {
		return UserGrpcServiceGrpc.newBlockingStub(channel);
	}
}

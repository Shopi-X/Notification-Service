package com.shopix.notification.kafka;

import com.shopix.notification.dto.EmailMassage;
import com.shopix.notification.entity.UserEntity;
import com.shopix.notification.repository.UserRepository;
import com.shopix.notification.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class KafkaConsumerService {
    private final EmailService emailService;
    private final UserRepository userRepository;
    @KafkaListener(
            topics = "email.update.topic",
            groupId = "notification-service",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consume(String request) {

        System.out.println("🔥 Received OrderUpdate #############  " + request);
        Optional<UserEntity> userEntity = userRepository.findById(request);
        userEntity.ifPresent(user -> {
            emailService.sendSimpleEmail(user.getEmail(), "Payment Completed successful",user.getFirstName()+" " + user.getLastName());
        });

    }
}

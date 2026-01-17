package com.shopix.notification.repository;

;
import com.shopix.notification.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, String> {
    public  UserEntity findByKeycloakId(String keycloakId);
}

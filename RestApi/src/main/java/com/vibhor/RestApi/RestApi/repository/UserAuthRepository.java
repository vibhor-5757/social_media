package com.vibhor.RestApi.RestApi.repository;

import com.vibhor.RestApi.RestApi.Models.User;
import com.vibhor.RestApi.RestApi.Models.UserAuth;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserAuthRepository extends JpaRepository<UserAuth, Integer> {
    Optional<UserAuth> findByUsername(String username);
}

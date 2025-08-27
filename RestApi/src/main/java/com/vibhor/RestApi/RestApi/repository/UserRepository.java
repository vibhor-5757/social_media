package com.vibhor.RestApi.RestApi.repository;

import com.vibhor.RestApi.RestApi.Models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
    User findByUsername(String username);
}

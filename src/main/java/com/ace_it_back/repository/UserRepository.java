package com.ace_it_back.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ace_it_back.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    Optional<User> getUserById(Long id);
}

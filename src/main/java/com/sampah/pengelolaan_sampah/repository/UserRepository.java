package com.sampah.pengelolaan_sampah.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sampah.pengelolaan_sampah.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByUsername(String username);
}
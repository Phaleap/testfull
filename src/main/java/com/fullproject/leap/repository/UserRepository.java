package com.fullproject.leap.repository;


import com.fullproject.leap.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
}
package com.kavya.springbootbackend.repository;

import com.kavya.springbootbackend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}

package com.example.school_management_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import com.example.school_management_system.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);
}

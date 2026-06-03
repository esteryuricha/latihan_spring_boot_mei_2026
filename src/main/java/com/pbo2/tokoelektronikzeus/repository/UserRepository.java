package com.pbo2.tokoelektronikzeus.repository;

import com.pbo2.tokoelektronikzeus.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsernameAndPassword(String username, String password);
}
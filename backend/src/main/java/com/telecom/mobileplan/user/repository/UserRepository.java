package com.telecom.mobileplan.user.repository;

import com.telecom.mobileplan.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    Optional<User> findByMobileNumber(String mobileNumber);

    // ✅ ADD THIS (single DB hit)
    Optional<User> findByEmailOrMobileNumber(String email, String mobileNumber);
}

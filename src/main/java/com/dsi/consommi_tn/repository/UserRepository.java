package com.dsi.consommi_tn.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.dsi.consommi_tn.entities.User;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
package com.doziem.Library_Management.repository;

import com.doziem.Library_Management.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, String > {

    Optional<User> findByEmail(String email);
}

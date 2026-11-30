package com.findit.finditt.repositoty;

import com.findit.finditt.entity.User;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findByEmail(String email);
//    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}

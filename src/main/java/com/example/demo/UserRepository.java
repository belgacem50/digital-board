package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    // دالة سحرية من Spring Data JPA تجلب المستخدم حسب الـ username
    Optional<User> findByUsername(String username);
}
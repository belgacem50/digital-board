package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User loginRequest) {
        // البحث عن المستخدم في جدول USERS الذي أنشأناه في أوراكل
        Optional<User> user = userRepository.findByUsername(loginRequest.getUsername());

        if (user.isPresent() && user.get().getPassword().equals(loginRequest.getPassword())) {
            // نرسل الكائن كاملاً (بما في ذلك الـ role) للمتصفح
            return ResponseEntity.ok(user.get());
        }
        
        // إذا كانت البيانات خاطئة
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Username ou Password incorrect !");
    }
}
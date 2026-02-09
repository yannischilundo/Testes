package com.safedrive;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;

@SpringBootApplication
@RestController
@RequestMapping("/api/test")
public class BackendApplication {

    // Lista temporária de usuários (em memória)
    private static List<Map<String, Object>> users = new ArrayList<>();

    public static void main(String[] args) {
        SpringApplication.run(BackendApplication.class, args);
    }
    
    @GetMapping("/hello")
    public Map<String, String> hello() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "SafeDrive API está funcionando!");
        response.put("status", "online");
        response.put("version", "1.0.0");
        return response;
    }
    
    @GetMapping("/users")
    public List<Map<String, Object>> getAllUsers() {
        return users;
    }
    
    @PostMapping("/users")
    public Map<String, Object> createUser(@RequestBody Map<String, String> userData) {
        Map<String, Object> user = new HashMap<>();
        user.put("id", UUID.randomUUID().toString());
        user.put("email", userData.get("email"));
        user.put("name", userData.get("name"));
        user.put("phone", userData.get("phone"));
        user.put("createdAt", LocalDateTime.now().toString());
        
        users.add(user);
        return user;
    }
    
    @GetMapping("/users/count")
    public Map<String, Object> countUsers() {
        Map<String, Object> response = new HashMap<>();
        response.put("count", users.size());
        response.put("message", "Total de usuários");
        return response;
    }
}
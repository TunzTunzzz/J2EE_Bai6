package com.example.bai4.service;

import com.example.bai4.model.Account;
import com.example.bai4.model.Role;
import com.example.bai4.repository.AccountRepository;
import com.example.bai4.repository.RoleRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class DataSeederService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostConstruct
    public void seedData() {
        // Tạo role nếu chưa có
        if (roleRepository.count() == 0) {
            Role adminRole = new Role();
            adminRole.setName("ROLE_ADMIN");
            roleRepository.save(adminRole);

            Role userRole = new Role();
            userRole.setName("ROLE_USER");
            roleRepository.save(userRole);
        }

        // Tạo tài khoản nếu chưa có
        if (accountRepository.count() == 0) {
            Role adminRole = roleRepository.findByName("ROLE_ADMIN");
            Role userRole = roleRepository.findByName("ROLE_USER");

            // Tài khoản admin - password: admin123
            Account admin = new Account();
            admin.setLogin_name("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            Set<Role> adminRoles = new HashSet<>();
            adminRoles.add(adminRole);
            admin.setRoles(adminRoles);
            accountRepository.save(admin);

            // Tài khoản user1 - password: 123456
            Account user1 = new Account();
            user1.setLogin_name("user1");
            user1.setPassword(passwordEncoder.encode("123456"));
            Set<Role> userRoles = new HashSet<>();
            userRoles.add(userRole);
            user1.setRoles(userRoles);
            accountRepository.save(user1);

            System.out.println("=== DU LIEU MAU DA DUOC TAO ===");
            System.out.println("admin / admin123 -> ROLE_ADMIN");
            System.out.println("user1 / 123456   -> ROLE_USER");
        }
    }
}

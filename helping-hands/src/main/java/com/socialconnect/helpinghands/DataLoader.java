package com.socialconnect.helpinghands;

import org.springframework.boot.CommandLineRunner;

import com.socialconnect.helpinghands.model.User;
import com.socialconnect.helpinghands.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

//@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        if (!userRepository.existsByEmail("girigattu@gmail.com")) { // Use existsByEmail to prevent errors
            User admin = new User();
            admin.setName("Giri gattu");
            admin.setEmail("vengamunireddy040404@gmail.com");
            
            // Hash the password before saving
            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
            admin.setPassword(encoder.encode("Giri@123"));
            
            admin.setAddress("Pulivendula");
            admin.setPhone("9876543210");
            admin.setRole("Admin");
            admin.setStatus("Approved");

            userRepository.save(admin);
            System.out.println("✅ Admin user inserted successfully!");
        } else {
            System.out.println("⚠️ Admin user already exists!");
        }
    }
}

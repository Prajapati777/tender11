package com.tender.service;

import com.tender.entity.User;
import com.tender.entity.Category;
import com.tender.repository.UserRepository;
import com.tender.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.util.Arrays;

/**
 * Database initialization with default data
 */
@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        initializeDefaultData();
    }

    private void initializeDefaultData() {
        // Check if admin exists
        if (userRepository.findByEmail("admin@tender.com").isEmpty()) {
            User admin = User.builder()
                    .name("System Administrator")
                    .email("admin@tender.com")
                    .password(passwordEncoder.encode("Admin@123"))
                    .phone("9999999999")
                    .role(User.UserRole.ADMIN)
                    .status(User.UserStatus.ACTIVE)
                    .verified(true)
                    .build();
            userRepository.save(admin);
            System.out.println("Default admin user created!");
        }

        // Initialize categories
        if (categoryRepository.count() == 0) {
            String[] categories = {
                    "Construction", "IT & Software", "Marketing", "Consulting",
                    "Design", "Writing", "Finance", "HR Services"
            };

            String[] descriptions = {
                    "Construction and civil engineering projects",
                    "Software development and IT services",
                    "Marketing and advertising services",
                    "Business consulting services",
                    "Graphic and product design services",
                    "Content writing and copywriting",
                    "Financial services and accounting",
                    "Human resources and recruitment"
            };

            for (int i = 0; i < categories.length; i++) {
                Category category = Category.builder()
                        .name(categories[i])
                        .description(descriptions[i])
                        .isActive(true)
                        .build();
                categoryRepository.save(category);
            }
            System.out.println("Default categories created!");
        }
    }
}

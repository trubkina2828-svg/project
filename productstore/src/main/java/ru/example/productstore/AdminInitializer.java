package ru.example.productstore;

import ru.example.productstore.user.User;
import ru.example.productstore.user.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminInitializer {

    @Bean
    public CommandLineRunner createAdmin(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            if (!userRepository.existsByUsername("admin")) {

                User admin = new User();

                admin.setFullName("Администратор");
                admin.setUsername("admin");
                admin.setEmail("admin@productstore.ru");
                admin.setPassword(
                        passwordEncoder.encode("Admin12345")
                );
                admin.setRole("ADMIN");

                userRepository.save(admin);

                System.out.println(
                        "Учетная запись администратора создана"
                );
            }
        };
    }
}

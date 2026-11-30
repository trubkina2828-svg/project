package ru.example.productstore.user;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User registerUser(User user) {
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new IllegalArgumentException("Этот логин уже занят");
        }

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new IllegalArgumentException("Эта почта уже зарегистрирована");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        user.setRole("SELLER");

        return userRepository.save(user);
    }

    public void changeUserRole(Long userId, String role) {

        if (!role.equals("ADMIN")
                && !role.equals("SELLER")
                && !role.equals("WAREHOUSE")) {
            throw new IllegalArgumentException("Недопустимая роль");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Пользователь не найден"));

        user.setRole(role);
        userRepository.save(user);
    }

}

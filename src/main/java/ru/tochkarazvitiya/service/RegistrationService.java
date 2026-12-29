package ru.tochkarazvitiya.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.tochkarazvitiya.entity.AppUser;
import ru.tochkarazvitiya.repository.UserRepository;

@Service
public class RegistrationService {
    private final UserRepository users;
    private final PasswordEncoder encoder;
    public RegistrationService(UserRepository users, PasswordEncoder encoder) {
        this.users=users; this.encoder=encoder;
    }
    @Transactional
    public void register(String name, String email, String password) {
        String normalized=email.trim().toLowerCase();
        if (users.existsByEmail(normalized)) throw new IllegalArgumentException("Аккаунт с такой почтой уже существует.");
        users.save(new AppUser(normalized, encoder.encode(password), name.trim()));
    }
}

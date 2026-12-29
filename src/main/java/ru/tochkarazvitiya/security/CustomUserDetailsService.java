package ru.tochkarazvitiya.security;

import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import ru.tochkarazvitiya.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository users;
    public CustomUserDetailsService(UserRepository users) { this.users = users; }
    @Override public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        var user = users.findByEmail(username.toLowerCase())
                .orElseThrow(() -> new UsernameNotFoundException("Пользователь не найден"));
        return User.withUsername(user.getEmail()).password(user.getPassword()).roles("USER").build();
    }
}

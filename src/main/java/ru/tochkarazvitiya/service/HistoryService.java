package ru.tochkarazvitiya.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.tochkarazvitiya.entity.*;
import ru.tochkarazvitiya.repository.*;
import java.util.List;

@Service
public class HistoryService {
    private final GenerationRepository generations;
    private final UserRepository users;
    public HistoryService(GenerationRepository generations, UserRepository users) {
        this.generations=generations; this.users=users;
    }
    @Transactional
    public void save(String email, String type, String prompt, String result) {
        AppUser user=users.findByEmail(email).orElseThrow();
        generations.save(new Generation(user,type,prompt,result));
    }
    public List<Generation> list(String email) {
        return generations.findTop50ByUserEmailOrderByCreatedAtDesc(email);
    }
    @Transactional
    public void delete(Long id, String email) {
        var item=generations.findByIdAndUserEmail(id,email).orElseThrow();
        generations.delete(item);
    }
}

package ru.tochkarazvitiya.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.tochkarazvitiya.entity.Generation;
import java.util.List;
public interface GenerationRepository extends JpaRepository<Generation, Long> {
    List<Generation> findTop50ByUserEmailOrderByCreatedAtDesc(String email);
    java.util.Optional<Generation> findByIdAndUserEmail(Long id, String email);
}

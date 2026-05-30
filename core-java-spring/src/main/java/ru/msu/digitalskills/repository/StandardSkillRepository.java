package ru.msu.digitalskills.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.msu.digitalskills.model.StandardSkill;
import java.util.List;

public interface StandardSkillRepository extends JpaRepository<StandardSkill, String> {
    List<StandardSkill> findByNameContainingIgnoreCaseOrCodeContainingIgnoreCase(String name, String code);
}

package ru.msu.digitalskills.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.msu.digitalskills.model.CustomSkill;
import ru.msu.digitalskills.model.CustomSkillId;
import java.util.List;

public interface CustomSkillRepository extends JpaRepository<CustomSkill, CustomSkillId> {
    List<CustomSkill> findByCode(String code);
}

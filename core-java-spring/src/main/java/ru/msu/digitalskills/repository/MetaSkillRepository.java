package ru.msu.digitalskills.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.msu.digitalskills.model.MetaSkill;

public interface MetaSkillRepository extends JpaRepository<MetaSkill, String> {}

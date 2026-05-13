package com.resumebuilder.demoresumebuilder.Repository;

import com.resumebuilder.demoresumebuilder.Entity.Skill;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SkillRepository extends JpaRepository<Skill ,Long> {
}

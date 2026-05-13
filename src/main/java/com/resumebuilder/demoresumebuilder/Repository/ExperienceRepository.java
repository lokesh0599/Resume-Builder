package com.resumebuilder.demoresumebuilder.Repository;


import com.resumebuilder.demoresumebuilder.Entity.Experience;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExperienceRepository extends JpaRepository<Experience , Long>{
}
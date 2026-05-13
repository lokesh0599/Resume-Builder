package com.resumebuilder.demoresumebuilder.Repository;

import com.resumebuilder.demoresumebuilder.Entity.Education;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EducationRepository extends JpaRepository<Education , Long> {
}

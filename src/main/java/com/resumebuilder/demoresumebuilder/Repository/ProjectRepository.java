package com.resumebuilder.demoresumebuilder.Repository;

import com.resumebuilder.demoresumebuilder.Entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project ,Long> {
}

package com.resumebuilder.demoresumebuilder.Repository;

import com.resumebuilder.demoresumebuilder.Dto.ResumeDto;
import com.resumebuilder.demoresumebuilder.Entity.Resume;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;

public interface ResumeRepository extends JpaRepository<Resume ,Long > {

   Collection <ResumeDto> findByemail(String email);
}

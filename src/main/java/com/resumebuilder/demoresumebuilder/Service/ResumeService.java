package com.resumebuilder.demoresumebuilder.Service;

import com.resumebuilder.demoresumebuilder.Dto.ResumeDto;
import org.springframework.security.core.Authentication;

import java.util.List;
import java.util.stream.Stream;

public interface ResumeService {
    ResumeDto createNewResume(ResumeDto resumeDto , Authentication authentication);

    ResumeDto updateResume(ResumeDto resumeDto , Long id);

    List<ResumeDto> getAllResume(String email);


    void deleteResumeById(Long id);
}

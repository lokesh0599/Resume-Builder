package com.resumebuilder.demoresumebuilder.Dto;

import com.resumebuilder.demoresumebuilder.Entity.*;
import jakarta.persistence.Entity;
import lombok.*;

import java.util.List;
@Data
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class ResumeDto {
    private Long id;
    private Long userId;
    private String title;
    private String summary;
    private String email;

    private List<EducationDto> educations;
    private List<SkillDto> skills;
    private List<ExperienceDto> experiences;
    private List<ProjectDto> projects;
    private List<CertificateDto> certificates;
}

package com.resumebuilder.demoresumebuilder.Service;

import com.resumebuilder.demoresumebuilder.Dto.*;
import com.resumebuilder.demoresumebuilder.Entity.*;

import com.resumebuilder.demoresumebuilder.Repository.ResumeRepository;
import com.resumebuilder.demoresumebuilder.Repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;


@Service
@RequiredArgsConstructor
public class ResumeServiceimp implements ResumeService {


    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final ResumeRepository resumeRepository;

    @Transactional
    public ResumeDto createNewResume(ResumeDto resumeDto , Authentication authentication) {

        String username = authentication.getName();

        User user = userRepository.findByusername(username)
                .orElseThrow(() -> new RuntimeException("username not found"));

        Resume resume = Resume.builder().title(resumeDto.getTitle())
                .summary(resumeDto.getSummary()).email(resumeDto.getEmail()).build();

        resume.setUser(user);


        if (resumeDto.getEducations() != null) {
            List<Education> education = resumeDto.getEducations()
                    .stream()
                    .map(educationDto -> {
                        Education edu = Education.builder()
                                .college(educationDto.getCollege())
                                .degree(educationDto.getDegree())
                                .startYear(educationDto.getStartYear())
                                .endYear(educationDto.getEndYear())
                                .percentage(educationDto.getPercentage())
                                .build();
                        edu.setResume(resume);
                        return edu;
                    }).collect(Collectors.toList());
            resume.setEducations(education);

        }

        if (resumeDto.getExperiences() != null) {
            List<Experience> experiences = resumeDto.getExperiences()
                    .stream()
                    .map(e -> {
                        Experience exp = Experience.builder()
                                .company(e.getCompany())
                                .role(e.getRole()).startDate(e.getStartDate())
                                .endDate(e.getEndDate()).description(e.getDescription())
                                .build();
                        exp.setResume(resume);
                        return exp;
                    }).toList();
            resume.setExperiences(experiences);
        }

        if (resumeDto.getSkills() != null) {
            List<Skill> skills = resumeDto.getSkills().stream().map(s -> {
                Skill sk = Skill.builder().skill(s.getSkill()).build();
                sk.setResume(resume);
                return sk;
            }).toList();
            resume.setSkills(skills);
        }

        if (resumeDto.getProjects() != null) {
            List<Project> projects = resumeDto.getProjects().stream().map(p -> {
                        Project pj = Project.builder().title(p.getTitle()
                                ).githubLink(p.getGithubLink()).startDate(p.getStartDate()).endDate(p.getEndDate())
                                .description(p.getDescription()).build();
                        pj.setResume(resume);
                        return pj;
                    }).toList();
            resume.setProjects(projects);
        }

        if (resumeDto.getCertificates() != null) {
            List<Certificate> certificate = resumeDto.getCertificates().stream().map(c ->
            {Certificate cf=
                    Certificate.builder().title(c.getTitle())
                            .startDate(c.getStartDate()).endDate(c.getEndDate())
                            .description(c.getDescription()).build();
                cf.setResume(resume);
                return cf;
            }).toList();

            resume.setCertificates(certificate);
        }
        Resume resume1 = resumeRepository.save(resume);
        return modelMapper.map(resume1,ResumeDto.class);
    }

    @Transactional
    public ResumeDto updateResume(ResumeDto resumeDto, Long id) {


        Resume existingresume = resumeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Resume not found" + id));
        existingresume.setTitle(resumeDto.getTitle());
        existingresume.setSummary(resumeDto.getSummary());
        existingresume.setEmail(resumeDto.getEmail());

        existingresume.getEducations().clear();
        if (resumeDto.getEducations() != null) {
            List<Education> neweducation = resumeDto.getEducations()
                    .stream()
                    .map(educationDto -> Education.builder()
                            .college(educationDto.getCollege())
                            .degree(educationDto.getDegree())
                            .startYear(educationDto.getStartYear())
                            .endYear(educationDto.getEndYear())
                            .percentage(educationDto.getPercentage())
                            .build()).toList();
            existingresume.getEducations().addAll(neweducation);
        }
        existingresume.getSkills().clear();
        if (resumeDto.getSkills() != null) {
            List<Skill> newSkills = resumeDto.getSkills().stream().map(s ->
                    Skill.builder().skill(s.getSkill()).build()).toList();

            existingresume.getSkills().addAll(newSkills);
        }
        existingresume.getProjects().clear();
        if (resumeDto.getProjects() != null) {
            List<Project> newProjects = resumeDto.getProjects().stream().map(p -> Project.builder().title(p.getTitle()
                            ).githubLink(p.getGithubLink()).startDate(p.getStartDate()).endDate(p.getEndDate())
                            .description(p.getDescription()).build())
                    .toList();
            existingresume.getProjects().addAll(newProjects);
        }
        existingresume.getExperiences().clear();
        if (resumeDto.getExperiences() != null) {
            List<Experience> newExperiences = resumeDto.getExperiences()
                    .stream()
                    .map(e -> Experience.builder()
                            .company(e.getCompany())
                            .role(e.getRole()).startDate(e.getStartDate())
                            .endDate(e.getEndDate()).description(e.getDescription())
                            .build()).toList();
            existingresume.getExperiences().addAll(newExperiences);
        }
        existingresume.getCertificates().clear();
        if (resumeDto.getCertificates() != null) {
            List<Certificate> newCertificate = resumeDto.getCertificates().stream().map(p ->
                    Certificate.builder().title(p.getTitle()
                            ).startDate(p.getStartDate()).endDate(p.getEndDate())
                            .description(p.getDescription()).build()).toList();
            existingresume.getCertificates().addAll(newCertificate);
        }
        Resume update = resumeRepository.save(existingresume);
        return modelMapper.map(update, ResumeDto.class);
    }

    public List<ResumeDto> getAllResume(String email) {
        return resumeRepository.findByemail(email).stream().map(resume -> modelMapper.map(resume, ResumeDto.class))
                .collect(Collectors.toUnmodifiableList());
    }


    public void deleteResumeById(Long id) {
        Resume exitingResume = resumeRepository.findById(id).orElseThrow(() -> new RuntimeException("Resume Not Found"));
        resumeRepository.delete(exitingResume);
    }
}



package com.resumebuilder.demoresumebuilder.Dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.*;

import java.time.LocalDate;

@Data
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class ExperienceDto {
    private Long id;
    private String company;
    private String role;

    private String startDate;
    private String endDate;
    @Column(length = 1000)
    private String description;
}


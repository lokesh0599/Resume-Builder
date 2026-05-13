package com.resumebuilder.demoresumebuilder.Dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Entity;
import lombok.*;

import java.time.LocalDate;

@Data
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class EducationDto {
    private Long id;
    private String college;
    private String degree;

    private String startYear;

    private String endYear;
    private Double percentage;
}

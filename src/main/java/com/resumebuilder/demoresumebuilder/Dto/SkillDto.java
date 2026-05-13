package com.resumebuilder.demoresumebuilder.Dto;

import jakarta.persistence.Entity;
import lombok.*;

@Data
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class SkillDto {
    private Long id;
    private String skill;
}

package com.resumebuilder.demoresumebuilder.Entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Education {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String college;
    private String degree;

    private String startYear;

    private String endYear;
    private Double percentage;
    @ManyToOne
    @JoinColumn(name = "resume_id")
    private Resume resume;

}

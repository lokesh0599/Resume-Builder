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
public class Experience {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String company;
    private String role;

    private String startDate;

    private String endDate;
    @Column(length = 1000)
    private String description;
    @ManyToOne
    @JoinColumn(name = "resume_id")
    private Resume resume;
}

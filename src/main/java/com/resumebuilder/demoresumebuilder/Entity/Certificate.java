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
public class Certificate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;

    private String startDate;

    private String endDate;
    private String description;
    @ManyToOne
    @JoinColumn(name = "resume_id")
    private Resume resume;
}

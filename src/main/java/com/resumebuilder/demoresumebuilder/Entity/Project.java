package com.resumebuilder.demoresumebuilder.Entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.stream.LongStream;

@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String githubLink;

    private String startDate;
    private String endDate;

    private String description;
    @ManyToOne
    @JoinColumn(name = "resume_id")
    private Resume resume;
}

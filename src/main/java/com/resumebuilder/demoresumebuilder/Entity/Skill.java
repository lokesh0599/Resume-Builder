package com.resumebuilder.demoresumebuilder.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Skill {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String skill;
    @ManyToOne
    @JoinColumn(name = "resume_id")
    private Resume resume;


}

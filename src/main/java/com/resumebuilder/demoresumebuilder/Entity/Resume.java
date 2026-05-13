package com.resumebuilder.demoresumebuilder.Entity;

import jakarta.persistence.*;
import lombok.*;


import java.util.List;

@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Resume {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String title;
    @Column(length = 100)
    private String summary;
    @Column(nullable = false)
    private String email;
    @ManyToOne
    @JoinColumn(name ="user_id")
    private User user;

    @OneToMany(mappedBy = "resume",cascade = CascadeType.ALL)
    private List<Education> educations;

    @OneToMany(mappedBy = "resume",cascade = CascadeType.ALL)
    private List<Skill> skills;

    @OneToMany(mappedBy = "resume",cascade = CascadeType.ALL)
    private List<Experience> experiences;

    @OneToMany(mappedBy = "resume" , cascade = CascadeType.ALL)
    private List<Project> projects;

    @OneToMany(mappedBy = "resume",cascade = CascadeType.ALL)
    private List<Certificate> certificates;
}

package com.resumebuilder.demoresumebuilder.Dto;

import com.resumebuilder.demoresumebuilder.Entity.Resume;
import com.resumebuilder.demoresumebuilder.Entity.RoleType;
import jakarta.persistence.Entity;
import lombok.*;

import javax.management.relation.Role;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Data
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor

public class UserDto {
    private Long id;
    private String username;
    private String email;
    private String password;
    private Set<RoleType> roles;
    private List<ResumeDto> resume;
}

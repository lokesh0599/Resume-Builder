package com.resumebuilder.demoresumebuilder.Dto;

import com.resumebuilder.demoresumebuilder.Entity.RoleType;
import lombok.*;

import java.util.Set;

@Data
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class SignupRequestDto {
    private Long id;
    private String username;
    private String email;
    private String password;
    private Set<RoleType> roles;
}

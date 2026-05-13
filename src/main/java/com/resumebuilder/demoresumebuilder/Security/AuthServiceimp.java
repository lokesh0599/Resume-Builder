package com.resumebuilder.demoresumebuilder.Security;

import com.resumebuilder.demoresumebuilder.Dto.SignupRequestDto;
import com.resumebuilder.demoresumebuilder.Entity.User;
import com.resumebuilder.demoresumebuilder.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceimp implements AuthService {
    private final AuthenticationManager authenticationManager;
    private final UserDetailServiceImp userDetailService;
    private final JwtSecurity jwtSecurity;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    public SignupRequestDto userSignup(SignupRequestDto signupRequestDto){
        User user = userRepository.findByUsername(signupRequestDto.getUsername());
        if(user != null) throw new IllegalArgumentException("user already exist");
        user = User.builder()
                .email(signupRequestDto.getEmail())
                .username(signupRequestDto.getUsername())
                .password(passwordEncoder.encode(signupRequestDto.getPassword()))
                .roles(signupRequestDto.getRoles()).build();
        userRepository.save(user);

        return modelMapper.map(user , SignupRequestDto.class);
    }


}

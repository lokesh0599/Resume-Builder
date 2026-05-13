package com.resumebuilder.demoresumebuilder.Security;

import com.resumebuilder.demoresumebuilder.Dto.SignupRequestDto;
import com.resumebuilder.demoresumebuilder.Entity.User;
import org.springframework.http.ResponseEntity;

public interface AuthService {
    SignupRequestDto userSignup(SignupRequestDto signupRequestDto);


}

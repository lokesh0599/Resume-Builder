package com.resumebuilder.demoresumebuilder.Controller;

import com.resumebuilder.demoresumebuilder.Dto.SignupRequestDto;
import com.resumebuilder.demoresumebuilder.Entity.User;
import com.resumebuilder.demoresumebuilder.Repository.UserRepository;
import com.resumebuilder.demoresumebuilder.Security.AuthService;
import com.resumebuilder.demoresumebuilder.Security.JwtSecurity;
import com.resumebuilder.demoresumebuilder.Security.UserDetailServiceImp;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/Auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final UserDetailServiceImp userDetailService;
    private final JwtSecurity jwtSecurity;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final AuthService authService;

    @PostMapping("/signup")
    @CrossOrigin(origins = "http://localhost:5173")
    public ResponseEntity<SignupRequestDto> userSignup(@RequestBody SignupRequestDto signupRequestDto){
       return ResponseEntity.ok(authService.userSignup(signupRequestDto));
    }
    @PostMapping("/login")
    @CrossOrigin(origins = "http://localhost:5173")
    public ResponseEntity<String> login(@RequestBody User user) {
        try {

            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
            UserDetails userDetails = userDetailService.loadUserByUsername(user.getUsername());
            String jwt = jwtSecurity.generateToken(userDetails.getUsername());
            return new ResponseEntity<>(jwt, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Exception occurred while createAuthenticationToken", e);
            return new ResponseEntity<>("Incorrect username and password", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }
}
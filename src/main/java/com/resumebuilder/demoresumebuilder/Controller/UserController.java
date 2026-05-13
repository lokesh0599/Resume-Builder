package com.resumebuilder.demoresumebuilder.Controller;

import com.resumebuilder.demoresumebuilder.Dto.ResumeDto;
import com.resumebuilder.demoresumebuilder.Dto.UserDto;
import com.resumebuilder.demoresumebuilder.Service.ResumeService;
import com.resumebuilder.demoresumebuilder.Service.UserService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")

@RequiredArgsConstructor
public class UserController {
    final UserService userService;


@GetMapping("/profile/{id}")
    public ResponseEntity<UserDto> getUserProfile(@PathVariable Long id){
    return ResponseEntity.ok(userService.getUserById(id));
}
@GetMapping("/hi")
public String hi(){
    return "hi";
}




}

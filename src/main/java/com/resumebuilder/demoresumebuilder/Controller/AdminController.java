package com.resumebuilder.demoresumebuilder.Controller;

import com.resumebuilder.demoresumebuilder.Dto.UserDto;
import com.resumebuilder.demoresumebuilder.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.stream.Stream;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {
    private final UserService userService;

@GetMapping("/allUser")
    public ResponseEntity<Stream<UserDto>> getAllUser(){
  return ResponseEntity.ok( userService.getAllUser());
}

}

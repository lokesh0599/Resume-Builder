package com.resumebuilder.demoresumebuilder.Controller;

import com.resumebuilder.demoresumebuilder.Dto.ResumeDto;
import com.resumebuilder.demoresumebuilder.Service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/resume")
@RequiredArgsConstructor
public class ResumeController {
    final ResumeService resumeService;

    @PostMapping("/create")
    public ResponseEntity<ResumeDto> createNewResume(@RequestBody ResumeDto resumeDto , Authentication authentication) {
        return ResponseEntity.ok(resumeService.createNewResume(resumeDto , authentication));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ResumeDto> updateResume(@RequestBody ResumeDto resumeDto, @PathVariable Long id) {
        return ResponseEntity.ok(resumeService.updateResume(resumeDto, id));
    }

    @GetMapping("/allresume")
    public ResponseEntity<List<ResumeDto>> getAllResume( Authentication authentication) {
        String email = authentication.getName();
        return ResponseEntity.ok(resumeService.getAllResume(email));
    }

    @DeleteMapping("/resumedeleate")
    public String deleteResumeById(@PathVariable Long id) {
        resumeService.deleteResumeById(id);
        return "Resume deleted successfully";
    }

}
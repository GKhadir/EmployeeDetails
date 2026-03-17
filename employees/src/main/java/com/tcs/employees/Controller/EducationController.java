package com.tcs.employees.Controller;
import com.tcs.employees.DTO.EducationDTO;
import com.tcs.employees.Service.EducationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/educations")
public class EducationController {

    @Autowired
    private EducationService educationService;

    @PostMapping("/{id}")
    public ResponseEntity<?> createEducation(@PathVariable Long id, @RequestBody EducationDTO educationRequestDto) {
        EducationDTO createdEducation = educationService.createEducation(id, educationRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdEducation);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getEducationById(@PathVariable Long id) {
        EducationDTO education = educationService.getEducationById(id);
        return ResponseEntity.ok(education);
    }

    @GetMapping
    public ResponseEntity<?> getAllEducations() {
        List<EducationDTO> educations = educationService.getAllEducations();
        return ResponseEntity.ok(educations);
    }

    @PutMapping("/{id}/{educationId}")
    public ResponseEntity<?> updateEducation( @PathVariable Long id, @PathVariable Long educationId, @RequestBody EducationDTO educationRequestDto) {
        EducationDTO updatedEducation = educationService.updateEducation(id, educationRequestDto, educationId);
        return ResponseEntity.ok(updatedEducation);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEducation(@PathVariable Long id) {
        educationService.deleteEducation(id);
        return ResponseEntity.noContent().build();
    }
}
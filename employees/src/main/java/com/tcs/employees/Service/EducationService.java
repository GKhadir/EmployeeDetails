package com.tcs.employees.Service;

import com.tcs.employees.DTO.EducationDTO;

import java.util.List;

public interface EducationService {
    EducationDTO createEducation(Long id,EducationDTO educationRequestDto);
    EducationDTO getEducationById(Long id);
    List<EducationDTO> getAllEducations();
    EducationDTO updateEducation(Long id, EducationDTO educationRequestDto,Long EducationId);
    void deleteEducation(Long id);
}

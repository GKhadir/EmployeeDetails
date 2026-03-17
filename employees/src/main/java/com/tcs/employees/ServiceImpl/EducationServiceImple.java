package com.tcs.employees.ServiceImpl;

import com.tcs.employees.DTO.EducationDTO;
import com.tcs.employees.Entity.Education;
import com.tcs.employees.Entity.Employee;
import com.tcs.employees.Exception.EmployeeNotFoundException;
import com.tcs.employees.Repositry.EducationRepositry;
import com.tcs.employees.Repositry.EmployeeRepositry;
import com.tcs.employees.Service.EducationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EducationServiceImple implements EducationService {

    @Autowired
    private EducationRepositry educationRepository;
    @Autowired
    private EmployeeRepositry employeeRepository;

    @Override
    public EducationDTO createEducation(Long id,EducationDTO educationRequestDto) {
        Education education = new Education();
        education.setDegree(educationRequestDto.getDegree());
        education.setUniversity(educationRequestDto.getUniversity());
        education.setGraduationYear(educationRequestDto.getGraduationYear());
        Education savedEducation = educationRepository.save(education);
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));
        employee.setEducation(savedEducation);
        employeeRepository.save(employee);
        return mapToEducationDTO(savedEducation);
    }

    @Override
    public EducationDTO getEducationById(Long id) {
        Education education = educationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Education with id " + id + " not found"));
        return mapToEducationDTO(education);
    }

    @Override
    public List<EducationDTO> getAllEducations() {
        return educationRepository.findAll()
                .stream()
                .map(this::mapToEducationDTO)
                .collect(Collectors.toList());
    }

    @Override
    public EducationDTO updateEducation(Long id, EducationDTO educationRequestDto,Long EducationId) {
        Education education = educationRepository.findById(EducationId)
                .orElseThrow(() -> new RuntimeException("Education with id " + id + " not found"));

        education.setDegree(educationRequestDto.getDegree());
        education.setUniversity(educationRequestDto.getUniversity());
        education.setGraduationYear(educationRequestDto.getGraduationYear());
        Education updatedEducation = educationRepository.save(education);
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));
        employee.setEducation(updatedEducation);
        employeeRepository.save(employee);
        return mapToEducationDTO(updatedEducation);
    }

    @Override
    public void deleteEducation(Long id) {
        Education education = educationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Education with id " + id + " not found"));
        educationRepository.delete(education);
    }

    private Education mapToEducation(EducationDTO dto) {
        if (dto == null) return null;
        Education education = new Education();
        education.setDegree(dto.getDegree());
        education.setUniversity(dto.getUniversity());
        education.setGraduationYear(dto.getGraduationYear());
        return education;
    }

    private EducationDTO mapToEducationDTO(Education education) {
        if (education == null) return null;
        EducationDTO dto = new EducationDTO();
        dto.setDegree(education.getDegree());
        dto.setUniversity(education.getUniversity());
        dto.setGraduationYear(education.getGraduationYear());
        return dto;
    }
}
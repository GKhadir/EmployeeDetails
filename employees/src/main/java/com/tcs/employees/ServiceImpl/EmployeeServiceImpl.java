package com.tcs.employees.ServiceImpl;

import com.tcs.employees.DTO.AddressDTO;
import com.tcs.employees.DTO.EducationDTO;
import com.tcs.employees.DTO.EmployeeRequestDto;
import com.tcs.employees.DTO.EmployeeResponceDto;
import com.tcs.employees.Exception.EmployeeNotFoundException;
import com.tcs.employees.Entity.Employee;
import com.tcs.employees.Repositry.EmployeeRepositry;
import com.tcs.employees.Service.EmployeeService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepositry employeeRepository;

    public EmployeeServiceImpl(EmployeeRepositry employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public EmployeeResponceDto createEmployee(EmployeeRequestDto employeeRequestDto) {
        Employee employee = mapToEntity(employeeRequestDto);
        Employee saved = employeeRepository.save(employee);
        return mapToResponseDTO(saved);
    }

    @Override
    public EmployeeResponceDto getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));
        return mapToResponseDTO(employee);
    }

    @Override
    public List<EmployeeResponceDto> getAllEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public EmployeeResponceDto updateEmployee(Long id, EmployeeRequestDto employeeRequestDTO) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));

        employee.setFirstName(employeeRequestDTO.getFirstName());
        employee.setLastName(employeeRequestDTO.getLastName());
        employee.setEmail(employeeRequestDTO.getEmail());
        Employee updated = employeeRepository.save(employee);
        return mapToResponseDTO(updated);
    }

    @Override
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }

    @Override
    public EmployeeResponceDto findEmployeeByEmail(String email) {
        Employee employee = employeeRepository.findByEmail(email);
        return mapToResponseDTO(employee);
    }

    private Employee mapToEntity(EmployeeRequestDto dto) {
        Employee employee = new Employee();
        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setEmail(dto.getEmail());
        return employee;
    }

    private EmployeeResponceDto mapToResponseDTO(Employee employee) {
        EmployeeResponceDto dto = new EmployeeResponceDto();
        dto.setEmployeeId(employee.getEmployeeId());
        dto.setFirstName(employee.getFirstName());
        dto.setLastName(employee.getLastName());
        dto.setEmail(employee.getEmail());
        if (employee.getAddress() != null) {
            AddressDTO addressDTO = new AddressDTO();
            addressDTO.setStreet(employee.getAddress().getStreet());
            addressDTO.setCity(employee.getAddress().getCity());
            addressDTO.setState(employee.getAddress().getState());
            addressDTO.setPostalCode(employee.getAddress().getPostalCode());
            dto.setAddress(addressDTO);
        }
        if (employee.getEducation() != null) {
            EducationDTO educationDTO = new EducationDTO();
            educationDTO.setDegree(employee.getEducation().getDegree());
            educationDTO.setUniversity(employee.getEducation().getUniversity());
            educationDTO.setGraduationYear(employee.getEducation().getGraduationYear());
            dto.setEducation(educationDTO);
        }
        return dto;
    }

}

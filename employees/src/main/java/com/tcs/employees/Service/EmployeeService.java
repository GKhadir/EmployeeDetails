package com.tcs.employees.Service;

import com.tcs.employees.DTO.EmployeeRequestDto;
import com.tcs.employees.DTO.EmployeeResponceDto;

import java.util.List;

public interface EmployeeService {
    EmployeeResponceDto createEmployee(EmployeeRequestDto employeeRequestDto);
    EmployeeResponceDto getEmployeeById(Long id);
    List<EmployeeResponceDto> getAllEmployees();
    EmployeeResponceDto updateEmployee(Long id, EmployeeRequestDto employeeRequestDto);
    void deleteEmployee(Long id);
    EmployeeResponceDto findEmployeeByEmail(String email);
}

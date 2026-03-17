package com.tcs.employees.DTO;

import lombok.Data;

@Data
public class EmployeeResponceDto {
    private Long employeeId;
    private String firstName;
    private String lastName;
    private String email;
    private AddressDTO address;
    private EducationDTO education;
}

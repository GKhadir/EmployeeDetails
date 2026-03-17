package com.tcs.employees.Repositry;

import com.tcs.employees.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepositry extends JpaRepository<Employee, Long> {
    Employee findByEmail(String email);
}

package com.tcs.employees.Repositry;

import com.tcs.employees.Entity.Education;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EducationRepositry extends JpaRepository<Education, Long> {
}

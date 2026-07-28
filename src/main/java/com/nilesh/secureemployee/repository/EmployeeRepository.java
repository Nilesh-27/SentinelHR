package com.nilesh.secureemployee.repository;

import com.nilesh.secureemployee.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    boolean existsByEmail(String email);

    @Query("""
            SELECT COUNT(DISTINCT e.department)
            FROM Employee e
            """)
    long countDistinctDepartments();

}
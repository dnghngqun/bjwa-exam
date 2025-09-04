package com.example.salarymgmt.repository;

import com.example.salarymgmt.domain.Employee;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
  Optional<Employee> findByEmail(String email);

  @Query("""
    SELECT e FROM Employee e
      WHERE LOWER(e.name) LIKE LOWER(CONCAT('%', :q, '%'))
         OR LOWER(e.email) LIKE LOWER(CONCAT('%', :q, '%'))
         OR LOWER(e.department) LIKE LOWER(CONCAT('%', :q, '%'))
         OR LOWER(e.positionTitle) LIKE LOWER(CONCAT('%', :q, '%'))
  """)
  Page<Employee> search(@Param("q") String q, Pageable pageable);
}

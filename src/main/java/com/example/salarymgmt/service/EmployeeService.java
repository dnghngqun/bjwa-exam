package com.example.salarymgmt.service;

import com.example.salarymgmt.domain.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;

public interface EmployeeService {
  Page<Employee> findAll(String q, Pageable pageable);
  Employee save(Employee e);
  Optional<Employee> findById(Long id);
  void deleteById(Long id);
}

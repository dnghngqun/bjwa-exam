package com.example.salarymgmt.service;

import com.example.salarymgmt.domain.Employee;
import com.example.salarymgmt.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

  private final EmployeeRepository employeeRepository;

  @Override
  @Transactional(readOnly = true)
  public Page<Employee> findAll(String q, Pageable pageable) {
    if (q == null || q.trim().isEmpty()) {
      return employeeRepository.findAll(pageable);
    }
    return employeeRepository.search(q.trim(), pageable);
  }

  @Override
  public Employee save(Employee e) { return employeeRepository.save(e); }

  @Override
  @Transactional(readOnly = true)
  public Optional<Employee> findById(Long id) { return employeeRepository.findById(id); }

  @Override
  public void deleteById(Long id) { employeeRepository.deleteById(id); }
}

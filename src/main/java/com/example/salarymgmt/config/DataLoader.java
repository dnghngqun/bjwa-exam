package com.example.salarymgmt.config;

import com.example.salarymgmt.domain.Employee;
import com.example.salarymgmt.domain.EmployeeStatus;
import com.example.salarymgmt.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.stream.IntStream;

@Configuration
public class DataLoader {
  @Bean
  CommandLineRunner seed(EmployeeRepository repo) {
    return args -> {
      if (repo.count() == 0) {
        IntStream.range(1, 18).forEach(i -> {
          Employee e = new Employee();
          e.setName("Nhân viên " + i);
          e.setEmail("user" + i + "@company.vn");
          e.setPhone("09" + String.format("%08d", i));
          e.setDepartment(i % 2 == 0 ? "Kỹ thuật" : "Kinh doanh");
          e.setPositionTitle(i % 3 == 0 ? "Chuyên viên" : "Trưởng nhóm");
          e.setBaseSalary(new BigDecimal("15000000").add(new BigDecimal(1000000L * (i % 5))));
          e.setAllowance(new BigDecimal(500000L * (i % 3)));
          e.setJoinDate(LocalDate.now().minusDays(i * 15L));
          e.setStatus(i % 4 == 0 ? EmployeeStatus.INACTIVE : EmployeeStatus.ACTIVE);
          repo.save(e);
        });
      }
    };
  }
}

package com.example.salarymgmt.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "employees")
public class Employee {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank(message = "Họ tên không được để trống")
  @Size(max = 120, message = "Họ tên tối đa 120 ký tự")
  private String name;

  @NotBlank(message = "Email không được để trống")
  @Email(message = "Email không hợp lệ")
  @Size(max = 150)
  @Column(unique = true)
  private String email;

  @NotBlank(message = "Số điện thoại không được để trống")
  @Pattern(regexp = "^[0-9\\-\\+]{9,15}$", message = "Số điện thoại 9-15 ký tự số")
  private String phone;

  @NotBlank(message = "Phòng ban không được để trống")
  @Size(max = 80)
  private String department;

  @NotBlank(message = "Chức danh không được để trống")
  @Size(max = 80)
  private String positionTitle;

  @NotNull(message = "Lương cơ bản không được để trống")
  @DecimalMin(value = "0.0", inclusive = true, message = "Lương phải >= 0")
  @Digits(integer = 12, fraction = 2, message = "Lương tối đa 12 số và 2 số thập phân")
  private BigDecimal baseSalary = BigDecimal.ZERO;

  @NotNull(message = "Phụ cấp không được để trống")
  @DecimalMin(value = "0.0", inclusive = true, message = "Phụ cấp phải >= 0")
  @Digits(integer = 12, fraction = 2)
  private BigDecimal allowance = BigDecimal.ZERO;

  @PastOrPresent(message = "Ngày vào làm không được vượt quá hiện tại")
  private LocalDate joinDate;

  @Enumerated(EnumType.STRING)
  private EmployeeStatus status = EmployeeStatus.ACTIVE;

  public Employee() {}

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getName() { return name; }
  public void setName(String name) { this.name = name; }
  public String getEmail() { return email; }
  public void setEmail(String email) { this.email = email; }
  public String getPhone() { return phone; }
  public void setPhone(String phone) { this.phone = phone; }
  public String getDepartment() { return department; }
  public void setDepartment(String department) { this.department = department; }
  public String getPositionTitle() { return positionTitle; }
  public void setPositionTitle(String positionTitle) { this.positionTitle = positionTitle; }
  public BigDecimal getBaseSalary() { return baseSalary; }
  public void setBaseSalary(BigDecimal baseSalary) { this.baseSalary = baseSalary; }
  public BigDecimal getAllowance() { return allowance; }
  public void setAllowance(BigDecimal allowance) { this.allowance = allowance; }
  public LocalDate getJoinDate() { return joinDate; }
  public void setJoinDate(LocalDate joinDate) { this.joinDate = joinDate; }
  public EmployeeStatus getStatus() { return status; }
  public void setStatus(EmployeeStatus status) { this.status = status; }

  @Transient
  public BigDecimal getTotalSalary() {
    return (baseSalary == null ? BigDecimal.ZERO : baseSalary)
        .add(allowance == null ? BigDecimal.ZERO : allowance);
  }
}

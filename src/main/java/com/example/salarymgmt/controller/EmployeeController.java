package com.example.salarymgmt.controller;

import com.example.salarymgmt.domain.Employee;
import com.example.salarymgmt.domain.EmployeeStatus;
import com.example.salarymgmt.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.Optional;

@Controller
@RequiredArgsConstructor
@RequestMapping("/employees")
public class EmployeeController {

  private final EmployeeService employeeService;

  @GetMapping({""})
  public String list(
      @RequestParam(value = "q", required = false) String q,
      @RequestParam(value = "page", defaultValue = "0") int page,
      @RequestParam(value = "size", defaultValue = "8") int size,
      Model model) {

    try {
      Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "id"));
      Page<Employee> result = employeeService.findAll(q, pageable);
      System.out.println("DEBUG: Found " + result.getTotalElements() + " employees");
      model.addAttribute("employees", result);
      model.addAttribute("q", q);
      return "employees/list"; // Back to main template
    } catch (Exception e) {
      model.addAttribute("error", "Đã xảy ra lỗi khi lấy danh sách nhân viên");
      return "employees/list"; // Trở về template chính thức
    }
  }

  @GetMapping("/new")
  public String createForm(Model model) {
    model.addAttribute("employee", new Employee());
    model.addAttribute("statuses", EmployeeStatus.values());
    model.addAttribute("title", "Thêm nhân viên");
    return "employees/form";
  }

  @PostMapping
  public String create(@Valid @ModelAttribute("employee") Employee employee,
                       BindingResult bindingResult,
                       RedirectAttributes ra,
                       Model model) {
    if (bindingResult.hasErrors()) {
      model.addAttribute("statuses", EmployeeStatus.values());
      model.addAttribute("title", "Thêm nhân viên");
      return "employees/form";
    }
    employeeService.save(employee);
    ra.addFlashAttribute("success", "Thêm nhân viên thành công");
    return "redirect:/employees";
  }

  @GetMapping("/{id}/edit")
  public String editForm(@PathVariable Long id, Model model, RedirectAttributes ra) {
    Optional<Employee> opt = employeeService.findById(id);
    if (opt.isEmpty()) {
      ra.addFlashAttribute("error", "Không tìm thấy nhân viên");
      return "redirect:/employees";
    }
    model.addAttribute("employee", opt.get());
    model.addAttribute("statuses", EmployeeStatus.values());
    model.addAttribute("title", "Cập nhật nhân viên");
    return "employees/form";
  }

  @PostMapping("/{id}")
  public String update(@PathVariable Long id,
                       @Valid @ModelAttribute("employee") Employee employee,
                       BindingResult bindingResult,
                       RedirectAttributes ra,
                       Model model) {
    if (bindingResult.hasErrors()) {
      model.addAttribute("statuses", EmployeeStatus.values());
      model.addAttribute("title", "Cập nhật nhân viên");
      return "employees/form";
    }
    employee.setId(id);
    employeeService.save(employee);
    ra.addFlashAttribute("success", "Cập nhật nhân viên thành công");
    return "redirect:/employees";
  }

  @PostMapping("/{id}/delete")
  public String delete(@PathVariable Long id, RedirectAttributes ra) {
    employeeService.deleteById(id);
    ra.addFlashAttribute("success", "Đã xóa nhân viên");
    return "redirect:/employees";
  }

  @GetMapping("/{id}")
  public String detail(@PathVariable Long id, Model model, RedirectAttributes ra) {
    Optional<Employee> opt = employeeService.findById(id);
    if (opt.isEmpty()) {
      ra.addFlashAttribute("error", "Không tìm thấy nhân viên");
      return "redirect:/employees";
    }
    model.addAttribute("emp", opt.get());
    return "employees/detail";
  }
}

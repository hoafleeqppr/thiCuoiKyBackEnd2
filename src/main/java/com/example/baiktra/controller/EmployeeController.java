package com.example.baiktra.controller;

import com.example.baiktra.model.Employee;
import com.example.baiktra.repository.EmployeeRepository;
import com.example.baiktra.repository.GroupRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private GroupRepository groupRepository;

    @GetMapping("")
    public String listEmployees(Model model, @ModelAttribute("successMessage") String successMessage) {
        model.addAttribute("employees", employeeRepository.findLatestEmployees());
        return "employee-list";
    }


    @GetMapping("/detail/{id}")
    public String viewDetail(@PathVariable int id, Model model) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid employee ID: " + id));
        model.addAttribute("employee", employee);
        return "employee-detail";
    }


    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("employee", new Employee());
        model.addAttribute("classes", groupRepository.findAll());
        return "employee-add";
    }

    @PostMapping("/save")
    public String saveEmployee(@ModelAttribute("employee") Employee employee, RedirectAttributes redirectAttributes) {
        employeeRepository.save(employee);
        return "redirect:/employees";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") int id, Model model) {
        Optional<Employee> employeeOpt = employeeRepository.findById(id);
        if (employeeOpt.isPresent()) {
            model.addAttribute("employee", employeeOpt.get());
            model.addAttribute("classes", groupRepository.findAll());
            return "employee-edit"; // file EmployeeEdit.html
        } else {
            return "redirect:/employees";
        }
    }

    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable("id") int id, RedirectAttributes redirectAttributes) {
        employeeRepository.deleteById(id);

        return "redirect:/employees";
    }

    @GetMapping("/search")
    public String searchEmployees(@RequestParam("keyword") String keyword, Model model) {
        List<Employee> employees = employeeRepository.findByNameContainingIgnoreCase(keyword);
        model.addAttribute("employees", employees);
        return "employee-list";
    }
}

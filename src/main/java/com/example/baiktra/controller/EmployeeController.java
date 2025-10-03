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
@RequestMapping("/students")
public class EmployeeController {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private GroupRepository groupRepository;

    @GetMapping("")
    public String listStudents(Model model, @ModelAttribute("successMessage") String successMessage) {
        model.addAttribute("students", employeeRepository.findLatestStudents());
        return "student-list";
    }


    @GetMapping("/detail/{id}")
    public String viewDetail(@PathVariable int id, Model model) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid student ID: " + id));
        model.addAttribute("student", employee);
        return "student-detail";
    }


    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Employee());
        model.addAttribute("classes", groupRepository.findAll());
        return "student-add";
    }

    @PostMapping("/save")
    public String saveStudent(@ModelAttribute("student") Employee employee, RedirectAttributes redirectAttributes) {
        employeeRepository.save(employee);
        return "redirect:/students";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") int id, Model model) {
        Optional<Employee> studentOpt = employeeRepository.findById(id);
        if (studentOpt.isPresent()) {
            model.addAttribute("student", studentOpt.get());
            model.addAttribute("classes", groupRepository.findAll());
            return "student-edit"; // file EmployeeEdit.html
        } else {
            return "redirect:/students";
        }
    }

    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable("id") int id, RedirectAttributes redirectAttributes) {
        employeeRepository.deleteById(id);

        return "redirect:/students";
    }

    @GetMapping("/search")
    public String searchStudents(@RequestParam("keyword") String keyword, Model model) {
        List<Employee> employees = employeeRepository.findByNameContainingIgnoreCase(keyword);
        model.addAttribute("students", employees);
        return "student-list";
    }
}

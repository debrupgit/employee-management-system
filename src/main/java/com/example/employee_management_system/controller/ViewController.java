package com.example.employee_management_system.controller;

import com.example.employee_management_system.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import com.example.employee_management_system.entity.Employee;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ViewController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/view-employees")
    public String viewEmployees(Model model) {

        model.addAttribute(
                "employees",
                employeeService.getAllEmployees()
        );

        return "employees";
    }

    @GetMapping("/add-employee")
    public String showAddEmployeeForm(Model model){

        model.addAttribute("employee", new Employee());

        return "add-employee";
    }

//    @PostMapping("/save-employee")
//    public String saveEmployee(Employee employee){
//
//        employeeService.saveEmployee(employee);
//
//        return "redirect:/view-employees";
//    }

    @PostMapping("/save-employee")
    public String saveEmployee(
            @Valid @ModelAttribute Employee employee,
            BindingResult result) {

        if (result.hasErrors()) {
            return "add-employee";
        }

        employeeService.saveEmployee(employee);

        return "redirect:/view-employees";
    }
    @GetMapping("/edit-employee/{id}")
    public String showEditForm(
            @PathVariable Long id,
            Model model){

        Employee employee =
                employeeService.getEmployeeById(id);

        model.addAttribute("employee", employee);

        return "edit-employee";
    }
    //save updated employee
    @PostMapping("/update-employee")
    public String updateEmployee(
            @ModelAttribute Employee employee){

        employeeService.saveEmployee(employee);

        return "redirect:/view-employees";
    }
    @GetMapping("/delete-employee/{id}")
    public String deleteEmployee(@PathVariable Long id){

        employeeService.deleteEmployee(id);

        return "redirect:/view-employees";
    }
}
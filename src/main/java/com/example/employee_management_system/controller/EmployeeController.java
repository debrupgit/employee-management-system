package com.example.employee_management_system.controller;
import com.example.employee_management_system.entity.Employee;
import com.example.employee_management_system.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/employees")

public class EmployeeController
{
    @Autowired
    private EmployeeService employeeService;

    // Add employee
    @PostMapping
    public Employee addEmployee(@Valid @RequestBody Employee employee){
        return employeeService.saveEmployee(employee);
    }

    // Get all employees
    @GetMapping
    public List<Employee> getEmployees(){
        return employeeService.getAllEmployees();
    }
    // get all employees by dept.
    @GetMapping("/department/{department}")
    public List<Employee> getByDepartment(
            @PathVariable String department){

        return employeeService.getEmployeesByDepartment(department);
    }

    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Long id){
        return employeeService.getEmployeeById(id);
    }

    @PutMapping("/{id}")
    public Employee updateEmployee(
            @PathVariable Long id,
            @RequestBody Employee employee){

        return employeeService.updateEmployee(id, employee);
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id){

        employeeService.deleteEmployee(id);

        return "Employee deleted successfully";
    }

}

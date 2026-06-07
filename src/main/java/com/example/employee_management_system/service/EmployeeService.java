package com.example.employee_management_system.service;
import com.example.employee_management_system.entity.Employee;
import com.example.employee_management_system.exception.EmployeeNotFoundException;
import com.example.employee_management_system.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService
{
    @Autowired
    private EmployeeRepository employeeRepository;

    // Add employee
    public Employee saveEmployee(Employee employee){
        return employeeRepository.save(employee);
    }

    // Get all employees
    public List<Employee> getAllEmployees(){
        return employeeRepository.findAll();
    }

    public List<Employee> getEmployeesByDepartment(String department){
        return employeeRepository.findByDepartment(department);
    }

    public Employee updateEmployee(Long id, Employee updatedEmployee){

        Employee employee = employeeRepository.findById(id).orElse(null);

        if(employee != null){
            employee.setName(updatedEmployee.getName());
            employee.setEmail(updatedEmployee.getEmail());
            employee.setDepartment(updatedEmployee.getDepartment());

            return employeeRepository.save(employee);
        }

        return null;
    }

    public void deleteEmployee(Long id){
        employeeRepository.deleteById(id);
    }

    public Employee getEmployeeById(Long id){

        Employee employee =
                employeeRepository.findById(id).orElse(null);

        if(employee == null){
            throw new EmployeeNotFoundException(
                    "Employee not found with id: " + id
            );
        }

        return employee;
    }
}

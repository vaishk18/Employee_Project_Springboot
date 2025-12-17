package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService service;
    
    //POST - Create Employee details
    @PostMapping("/create")
    public Object createEmployee(@RequestParam String name,
                                   @RequestParam int age,
                                   @RequestParam char designation) {
        return service.createEmployee(name, age, designation);
    }
    
    //GET - Display Employees
    @GetMapping("/all")
    public List<Employee> getAllEmployees() {
        return service.getAllEmployees();
    }
    
    //PUT - Update Salary
    @PutMapping("/raise")
    public String raiseSalary(@RequestParam String name, @RequestParam int percentage) {
        return service.raiseSalary(name, percentage);
                
    }
}


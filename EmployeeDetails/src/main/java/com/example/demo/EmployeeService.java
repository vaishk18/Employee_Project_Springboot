package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repo;

    public Object createEmployee(String name, int age, char designation) {
        
    	long count = name.chars().filter(ch -> ch == ' ').count();
        if (count > 3)
            return "Invalid name (max 3 spaces allowed)";

        if (age < 20 || age > 60)
            return "Age must be between 20 and 60";
    	
    	double salary = 0;
        
        switch (Character.toUpperCase(designation)) {
            case 'P': salary = 20000; break;
            case 'M': salary = 25000; break;
            case 'T': salary = 15000; break;
            default: throw new RuntimeException("Invalid Designation");
        }
        Employee employee = new Employee(name, age, designation, salary);
        return repo.save(employee);
    }

    public List<Employee> getAllEmployees() {
        return repo.findAll();
    }

    public String raiseSalary(String name, int percentage) {

   	if (percentage >= 1 && percentage <= 10) {
   		return repo.findByName(name).map(employee -> {
            double updatedSalary = employee.getSalary() + (employee.getSalary() * percentage / 100);
            employee.setSalary(updatedSalary);
            repo.save(employee);
            return "Updated Salary";
        }).orElse("Employee Not Found");
   	}
   	else {
   		return "Invalid Percentage (1-10)";
   	}
           
    	
        
    }
}


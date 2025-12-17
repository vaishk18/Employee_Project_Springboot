package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int age;
    private char designation;
    private double salary;

    public Employee() {}

    public Employee(String name, int age, char designation, double salary) {
        this.name = name;
        this.age = age;
        this.designation = designation;
        this.salary = salary;
    }

    public Long getId() { 
    	return id; 
    }
    public String getName() { 
    	return name; 
    }
    public int getAge() {
    	return age; 
    }
    public char getDesignation() {
    	return designation; 
    }
    public double getSalary() {
    	return salary; 
    }

    public void setName(String name) {
    	this.name = name;
    }
    public void setAge(int age) {
    	this.age = age; 
    }
    public void setDesignation(char designation) {
    	this.designation = designation; 
    	}
    public void setSalary(double salary) {
    	this.salary = salary; 
    }
}
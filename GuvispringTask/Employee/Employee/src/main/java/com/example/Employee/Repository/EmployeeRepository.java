package com.example.Employee.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.Employee.Model.Employeemodel;

public interface EmployeeRepository extends MongoRepository<Employeemodel, String> {
    
}

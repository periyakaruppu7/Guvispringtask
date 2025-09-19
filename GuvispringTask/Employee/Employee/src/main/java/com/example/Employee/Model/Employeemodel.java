package com.example.Employee.Model;

import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection = "employee")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employeemodel {

    private String employeeid;
    private String employeename;
    private String employeeemail;
    private String employeelocation;

}

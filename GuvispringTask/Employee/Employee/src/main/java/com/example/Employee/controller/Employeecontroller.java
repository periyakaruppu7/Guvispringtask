package com.example.Employee.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.Employee.Model.Employeemodel;
import com.example.Employee.Repository.EmployeeRepository;

@Controller
public class Employeecontroller {

    @Autowired
    private EmployeeRepository employeeRepo;

    // landing page form
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("employee",new Employeemodel());
        return "index";
    }

    //insert data   

    @PostMapping("/save")
    public String saveEmployee(Employeemodel employee) {
        employeeRepo.save(employee);
        return "redirect:/viewemployees";
    }

    // view employees
    @GetMapping("/displayAll")
    @ResponseBody
    public ResponseEntity<?> getAllEmployees() {
        return ResponseEntity.ok(employeeRepo.findAll());
    }

    //display employees by id
    @GetMapping("/display/{Id}")
    @ResponseBody
    public ResponseEntity<?> getEmployeeById(@PathVariable("id") String employeeid) {
        return ResponseEntity.ok(employeeRepo.findById(employeeid));
    }

}

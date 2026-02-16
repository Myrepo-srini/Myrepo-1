package com.lms.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.lms.entity.Employe;
import com.lms.service.EmployeeService;

@RestController
@RequestMapping(value="/api")
public class EmployeController implements IEmployeController {
	
	public final EmployeeService employeeService;
	
	public EmployeController(EmployeeService  employeeService) {
		this.employeeService =employeeService;
	}
	
	@GetMapping("/msg")
	public String message() {
		return "hello world";
	}
	
	
    @PostMapping("/createEmployee")
	public void createEmployee(@RequestBody Employe emp ) {
		this.employeeService.createEmployee(emp);
		
	}
   
	@GetMapping("/allEmploye")
	public List<Employe> getAllEmploye() {
	
		return this.employeeService.getAllEmploye();
	}
	
	@DeleteMapping("/delete/{id}")
	public void deleteEmploye(@PathVariable() int id) {
		 this.employeeService.deleteEmploye(id);
	}
	@PatchMapping("/updateEmployee/{id}")
    public String updateEmploye(@PathVariable int id ,@RequestBody Employe emp) {
		
		return this.employeeService.updateEmployee(id ,emp);
	
       }


}

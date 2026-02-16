package com.lms.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.lms.controller.IEmployeController;
import com.lms.entity.Employe;
import com.lms.repository.EmployeRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional 
public class EmployeeService implements IEmployeeService{
	
	private EmployeRepository employeRepository;
	
	public EmployeeService(EmployeRepository employeRepository) {
		this.employeRepository =  employeRepository;
		
	}

	@Override
	public void createEmployee(Employe emp) {
		this.employeRepository.save(emp);
		
	}

	public List<Employe> getAllEmploye() {
		// TODO Auto-generated method stub
		return this.employeRepository.findAll();
	}

	public void deleteEmploye(int id) {
		
	 this.employeRepository.deleteById(id);

	}

	public String updateEmployee(int id ,Employe emp) {
		
		String msg ="updated";
		Employe existing = this.employeRepository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
		
			
			 existing.setEmpId(emp.getEmpId());
		        existing.setEmpName(emp.getEmpName());
		        existing.setContactNo(emp.getContactNo());
		        existing.setEmail(emp.getEmail());
		        existing.setDeptName(emp.getDeptName());
		        existing.setDesignation(emp.getDesignation());
		        existing.setCreatedDate(emp.getCreatedDate());
		        existing.setUserName(emp.getUserName());
		        existing.setPassword(emp.getPassword());
		        existing.setSickLeaveBalance(emp.getSickLeaveBalance());
		        existing.setPaidLeaveBalance(emp.getPaidLeaveBalance());
		        existing.setRole(emp.getRole());
			
	
		 this.employeRepository.save(existing);
		 return msg ;
	}


}

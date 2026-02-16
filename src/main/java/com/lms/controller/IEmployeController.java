package com.lms.controller;

import java.util.List;

import com.lms.entity.Employe;



public interface IEmployeController {

	public void createEmployee(Employe emp) ;
	public List<Employe> getAllEmploye();
	
}

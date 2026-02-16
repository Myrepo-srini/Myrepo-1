package com.lms.entity;

import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.ToString;



@ToString
@Data
@Entity
@Table(name="Employee" )
public class Employe {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer id;
	private Integer empId;
	private String empName ;
	private Long contactNo ;
	private String email;
	private String deptName;
	private String designation;
	private Date createdDate;
	private String userName;
	private String password;
	private Integer sickLeaveBalance;
	private Integer paidLeaveBalance;
	private String role;
	
	public Employe() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Employe(Integer id, Integer empId, String empName, Long contactNo, String email, String deptName,
			String designation, Date createdDate, String userName, String password, Integer sickLeaveBalance,
			Integer paidLeaveBalance, String role) {
		super();
		this.id = id;
		this.empId = empId;
		this.empName = empName;
		this.contactNo = contactNo;
		this.email = email;
		this.deptName = deptName;
		this.designation = designation;
		this.createdDate = createdDate;
		this.userName = userName;
		this.password = password;
		this.sickLeaveBalance = sickLeaveBalance;
		this.paidLeaveBalance = paidLeaveBalance;
		this.role = role;
	}

	

}

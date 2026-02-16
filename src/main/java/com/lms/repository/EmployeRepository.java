package com.lms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lms.entity.Employe;

@Repository
public interface EmployeRepository  extends JpaRepository<Employe, Integer> {

}

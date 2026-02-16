package com.lms.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
//@ComponentScan({"com.lms.controller",
//	    "com.lms.service",
//	    "com.lms.repository",
//	    "com.lms.entity"})
@ComponentScan(basePackages = "com.lms")
@EnableJpaRepositories(basePackages = "com.lms.repository")
@EntityScan(basePackages = "com.lms.entity")
public class LmsApplication {

	public static void main(String[] args) {
		SpringApplication.run(LmsApplication.class, args);
		System.out.println("server is running");
	}

}

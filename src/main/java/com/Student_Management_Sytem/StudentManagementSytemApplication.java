package com.Student_Management_Sytem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class StudentManagementSytemApplication {

	public static void main(String[] args) {
		SpringApplication.run(StudentManagementSytemApplication.class, args);
	}

}

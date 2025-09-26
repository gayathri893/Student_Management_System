package org.springboot.studentservice.repository;

import org.springboot.studentservice.dto.student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<student, Integer> {
	
	
	

}

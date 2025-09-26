package org.springboot.studentservice.service;

import org.springboot.studentservice.dao.StudentDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
	
	@Autowired
	private StudentDao studentDao;

}

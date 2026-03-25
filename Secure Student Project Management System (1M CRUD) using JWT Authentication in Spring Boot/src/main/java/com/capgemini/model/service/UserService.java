package com.capgemini.model.service;

import com.capgemini.model.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.capgemini.model.entity.Student;

@Service
public class UserService {

	@Autowired
	StudentRepository studentRepository;
	
	@Autowired
	PasswordEncoder passwordEncoder;

	UserService(StudentRepository studentRepository) {
		this.studentRepository = studentRepository;
	}
	
	public Student saveUser(Student student) {
		student.setPassword(passwordEncoder.encode(student.getPassword()));		return studentRepository.save(student);
//		return null;
	}
}
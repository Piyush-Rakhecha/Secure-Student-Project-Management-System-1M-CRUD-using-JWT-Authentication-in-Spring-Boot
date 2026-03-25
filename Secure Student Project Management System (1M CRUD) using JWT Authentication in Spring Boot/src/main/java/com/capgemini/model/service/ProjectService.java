package com.capgemini.model.service;

import com.capgemini.model.entity.Project;
import com.capgemini.model.entity.Student;
import com.capgemini.model.repository.ProjectRepository;
import com.capgemini.model.repository.StudentRepository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private StudentRepository studentRepository;

    public Project addProject(Integer studentId, Project project) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        project.setStudent(student);
        return projectRepository.save(project);
    }

    public List<Project> getProjectsByStudent(Integer studentId) {
        return projectRepository.findByStudentId(studentId);
    }
}
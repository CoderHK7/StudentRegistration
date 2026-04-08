package com.example.demo.service;


import java.util.List;

import com.example.demo.entity.Student;


public interface Studentservice {

    Student saveStudent(Student student);
    List<Student> getAllStudents();
    Student getStudentById(Long id);
    Student updateStudent(Long id, Student student);
    void deleteStudent(Long id);
    Student getByEmail(String email);
}

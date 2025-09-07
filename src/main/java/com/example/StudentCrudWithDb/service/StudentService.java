package com.example.StudentCrudWithDb.service;

import com.example.StudentCrudWithDb.model.Student;
import com.example.StudentCrudWithDb.response.StudentResponse;

import java.util.List;

public interface StudentService {
    StudentResponse addStudent(Student student);

    StudentResponse addingMultipleStudents(List<Student> studentList);

    List<Student> getAllStudents();

    StudentResponse getStudentById(String id);

    StudentResponse deleteStudentById(String id);

    StudentResponse updateStudentById(String id,Student student);

    List<Student> getMaleStudentsOnly(String data);
}

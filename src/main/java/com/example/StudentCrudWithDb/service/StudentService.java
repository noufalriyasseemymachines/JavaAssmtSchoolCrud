package com.example.StudentCrudWithDb.service;

import com.example.StudentCrudWithDb.dto.StudentBasicDto;
import com.example.StudentCrudWithDb.dto.StudentDto;
import com.example.StudentCrudWithDb.model.Student;
import com.example.StudentCrudWithDb.response.StudentResponse;
import jakarta.validation.Valid;

import java.util.List;

public interface StudentService {
    StudentResponse addStudent(@Valid StudentDto studentDto);

    List<Student> getAllStudents();

    Student getStudentById(String id);

    StudentResponse deleteStudentById(String id);

    List<Student> getStudentByGender(String data);

    List<Student> getTop3Students();


    List<StudentBasicDto> getStudentsBasicDetails();

    StudentResponse updateStudentById(@Valid StudentDto student,String id);

    List<Student> getFirstRankedStudentsFomEachClass();

    List<Student> getStudentByName(String name);
}

package com.example.StudentCrudWithDb.service;

import com.example.StudentCrudWithDb.dto.TeacherDto;
import com.example.StudentCrudWithDb.model.Teacher;
import com.example.StudentCrudWithDb.response.StudentResponse;
import jakarta.validation.Valid;

import java.util.List;

public interface TeacherService {

    StudentResponse addTeacher(@Valid TeacherDto teacher);

    StudentResponse getAllTeachers();

    StudentResponse addTeachersList(@Valid List<TeacherDto> teachersList);

    StudentResponse getTeacherById(String id);

    StudentResponse deleteTeacherById(String id);

    StudentResponse updateTeacherById(@Valid TeacherDto teacherUpdateDto,String id);

    List<Teacher> searchTeacherByName(String name);
}

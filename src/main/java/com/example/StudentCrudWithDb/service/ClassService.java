package com.example.StudentCrudWithDb.service;

import com.example.StudentCrudWithDb.dto.ClassDto;
import com.example.StudentCrudWithDb.response.StudentResponse;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;


public interface ClassService {
    StudentResponse addClass(@Valid ClassDto classDto);

    StudentResponse getClasses();

    StudentResponse getClassById(String id);

    StudentResponse deleteClassById(String id);

    StudentResponse updateClassById(@Valid String id, ClassDto classDto);
}

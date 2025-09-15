package com.example.StudentCrudWithDb.service;

import com.example.StudentCrudWithDb.dto.SubjectDto;
import com.example.StudentCrudWithDb.response.StudentResponse;
import jakarta.validation.Valid;

public interface SubjectService {
    StudentResponse addSubject(@Valid SubjectDto subjectDto);

    StudentResponse getSubjects();

    StudentResponse getSubjectById(String id);

    StudentResponse deleteStudentById(String id);

}

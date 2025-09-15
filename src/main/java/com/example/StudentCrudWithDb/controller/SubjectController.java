package com.example.StudentCrudWithDb.controller;


import com.example.StudentCrudWithDb.dto.SubjectDto;
import com.example.StudentCrudWithDb.response.StudentResponse;
import com.example.StudentCrudWithDb.service.SubjectService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/subjects")
public class SubjectController {
    @Autowired
    private SubjectService subjectService;
    @PostMapping()
    public ResponseEntity<StudentResponse> addSubject(@Valid @RequestBody SubjectDto subjectDto){
        StudentResponse response=subjectService.addSubject(subjectDto);
        return ResponseEntity.ok(response);
    }
    @GetMapping()
    public ResponseEntity<StudentResponse> getSubjects(){
        StudentResponse response=subjectService.getSubjects();
        return ResponseEntity.ok(response);
    }
    @GetMapping("/{id}")
    public ResponseEntity<StudentResponse> getSubjectById(@PathVariable String id){
        StudentResponse response=subjectService.getSubjectById(id);
        return ResponseEntity.ok(response);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<StudentResponse> deleteStudentById(@PathVariable String id){
        StudentResponse response=subjectService.deleteStudentById(id);
        return ResponseEntity.ok(response);
    }

}

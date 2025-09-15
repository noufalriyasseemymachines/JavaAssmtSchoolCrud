package com.example.StudentCrudWithDb.controller;

import com.example.StudentCrudWithDb.dto.TeacherDto;
import com.example.StudentCrudWithDb.model.Teacher;
import com.example.StudentCrudWithDb.response.StudentResponse;
import com.example.StudentCrudWithDb.service.TeacherService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("teachers")
@RestController
public class TeacherController {
    @Autowired
    private TeacherService teacherService;

    @PostMapping()
    public ResponseEntity<StudentResponse> addTeacher(@Valid @RequestBody TeacherDto teacher){
        StudentResponse response=teacherService.addTeacher(teacher);
        return ResponseEntity.ok(response);
    }
    @PostMapping("/all-teachers")
    public ResponseEntity<StudentResponse>  addTeachersList(@Valid @RequestBody List<TeacherDto> teachersList){
        StudentResponse response=teacherService.addTeachersList(teachersList);
        return ResponseEntity.ok(response);
    }

    @GetMapping()
    public ResponseEntity<StudentResponse> getAllTeachers(){
        StudentResponse response=teacherService.getAllTeachers();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponse> getTeacherById(@PathVariable String id){
        StudentResponse response=teacherService.getTeacherById(id);
        return ResponseEntity.ok(response);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<StudentResponse> deleteTeacherById(@PathVariable String id){
        StudentResponse response=teacherService.deleteTeacherById(id);
        return ResponseEntity.ok(response);
    }
    @PutMapping("/{id}")
    public ResponseEntity<StudentResponse> updateStudentById(@Valid @RequestBody TeacherDto teacherUpdateDto,@PathVariable String id){
        StudentResponse response=teacherService.updateTeacherById(teacherUpdateDto,id);
        return ResponseEntity.ok(response);
    }
    @GetMapping("/teacher-by-name")
    public List<Teacher> searchTeacherByName(@RequestParam String name){
        return teacherService.searchTeacherByName(name);
    }

}

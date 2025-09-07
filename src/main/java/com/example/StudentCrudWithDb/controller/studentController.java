package com.example.StudentCrudWithDb.controller;

import com.example.StudentCrudWithDb.model.Student;
import com.example.StudentCrudWithDb.response.StudentResponse;
import com.example.StudentCrudWithDb.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class studentController {
    @Autowired
    private StudentService studentService;
    @PostMapping()
    public ResponseEntity<StudentResponse> addStudent(@RequestBody Student student){
        StudentResponse response=studentService.addStudent(student);
        return ResponseEntity.ok(response);
    }
    @PostMapping("/addingMultiple")
    public ResponseEntity<StudentResponse> addingMultipleStudents(@RequestBody List<Student> studentList){
        StudentResponse response=studentService.addingMultipleStudents(studentList);
        return ResponseEntity.ok(response);
    }
    @GetMapping()
    public List<Student> getAllStudents(){
        return studentService.getAllStudents();
    }
    @GetMapping("/{id}")
    public ResponseEntity<StudentResponse> getStudentById(@PathVariable String id){
        StudentResponse response= studentService.getStudentById(id);
        return ResponseEntity.ok(response);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<StudentResponse> deleteStudentById(@PathVariable String id){
        StudentResponse response=studentService.deleteStudentById(id);
        return ResponseEntity.ok(response);
    }
    @PutMapping("/{id}")
    public ResponseEntity<StudentResponse> updateStudentById(@PathVariable String id,@RequestBody Student student){
        StudentResponse response=studentService.updateStudentById(id,student);
        return ResponseEntity.ok(response);
    }
    @GetMapping("/gender-{data}")
    public List<Student> getMaleStudentsOnly(@PathVariable String data){
        return studentService.getMaleStudentsOnly(data);
    }
}

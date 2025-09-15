package com.example.StudentCrudWithDb.controller;

import com.example.StudentCrudWithDb.dto.StudentBasicDto;
import com.example.StudentCrudWithDb.dto.StudentDto;
import com.example.StudentCrudWithDb.model.Student;
import com.example.StudentCrudWithDb.response.StudentResponse;
import com.example.StudentCrudWithDb.service.StudentService;
import jakarta.validation.Valid;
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
    public ResponseEntity<StudentResponse> addStudent(@Valid @RequestBody StudentDto studentDto){
        StudentResponse response=studentService.addStudent(studentDto);
        return ResponseEntity.ok(response);
    }
    @GetMapping()
    public List<Student> getAllStudents(){
        return studentService.getAllStudents();
    }
    @GetMapping("/basic-details")
    public List<StudentBasicDto> getStudentsBasicDetails(){
        return studentService.getStudentsBasicDetails();
    }
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable String id){
        return studentService.getStudentById(id);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<StudentResponse> deleteStudentById(@PathVariable String id){
        StudentResponse response=studentService.deleteStudentById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/gender-{data}")
    public List<Student> getStudentByGender(@PathVariable String data){
        return studentService.getStudentByGender(data);
    }
    @GetMapping("/top-3-students")
    public List<Student> getTop3Students(){
        return studentService.getTop3Students();
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentResponse> updateStudentById(@Valid @RequestBody StudentDto student,@PathVariable String id){
        StudentResponse response=studentService.updateStudentById(student,id);
        return ResponseEntity.ok(response);
    }
    @GetMapping("/first-rank")
    public List<Student> getFirstRankedStudentsFromEachClass(){
        return studentService.getFirstRankedStudentsFomEachClass();
    }

    @GetMapping("/student-by-name")
    public List<Student> getStudentByName(@RequestParam String name){
        return studentService.getStudentByName(name);
    }
}

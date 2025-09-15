package com.example.StudentCrudWithDb.controller;

import com.example.StudentCrudWithDb.dto.ClassDto;
import com.example.StudentCrudWithDb.response.StudentResponse;
import com.example.StudentCrudWithDb.service.ClassService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/classes")
public class ClassController {
    private ClassService classService;
    public ClassController(ClassService classService){
        this.classService=classService;
    }
    @PostMapping()
    public ResponseEntity<StudentResponse> addClass(@Valid @RequestBody ClassDto classDto){
        StudentResponse response=classService.addClass(classDto);
        return ResponseEntity.ok(response);
    }
    @GetMapping()
    public ResponseEntity<StudentResponse> getClasses(){
        StudentResponse response=classService.getClasses();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponse> getClassById(@PathVariable String id){
        StudentResponse response=classService.getClassById(id);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<StudentResponse> deleteClassById(@PathVariable String id){
        StudentResponse response=classService.deleteClassById(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentResponse> updateClassById( @PathVariable String id,@Valid @RequestBody ClassDto classDto){
        StudentResponse response=classService.updateClassById(id,classDto);
        return ResponseEntity.ok(response);
    }

}

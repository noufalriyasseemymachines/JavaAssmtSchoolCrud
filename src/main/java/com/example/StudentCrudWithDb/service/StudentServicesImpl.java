package com.example.StudentCrudWithDb.service;

import com.example.StudentCrudWithDb.model.Student;
import com.example.StudentCrudWithDb.repository.StudentRepository;
import com.example.StudentCrudWithDb.response.StudentResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentServicesImpl implements StudentService {
    @Autowired
    private StudentRepository studentRepository;

    @Override
    public StudentResponse addStudent(Student student) {
        studentRepository.save(student);
        return new StudentResponse
                .Builder()
                .success(true)
                .message("student added succesfully")
                .data(student)
                .build();
    }

    @Override
    public StudentResponse addingMultipleStudents(List<Student> studentList) {
        if (studentList == null || studentList.isEmpty()) {
            return new StudentResponse
                    .Builder()
                    .success(false)
                    .message("Student list cannot be empty")
                    .build();
        }
        List<Student> savedStudentList = studentRepository.saveAll(studentList);
        List<String> savedStudentsIds = savedStudentList.stream().map(Student::getId).toList();
        return new StudentResponse
                .Builder()
                .success(true)
                .message("Students added succesfully")
                .data(savedStudentsIds)
                .build();
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public StudentResponse getStudentById(String id) {
        return studentRepository.findById(id).map(student -> new StudentResponse
                        .Builder()
                        .success(true)
                        .message("student fetched succesfully")
                        .data(student).build())
                .orElse(new StudentResponse
                        .Builder()
                        .success(false)
                        .message("there is no student with id " + id)
                        .build());

    }

    @Override
    public StudentResponse deleteStudentById(String id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return new StudentResponse
                    .Builder()
                    .success(true)
                    .message("student deleted succesfully with id " + id)
                    .build();
        }
        return new StudentResponse
                .Builder()
                .success(false)
                .message("there is no student with id " + id)
                .build();
    }

    @Override
    public StudentResponse updateStudentById(String id, Student student) {
        Optional<Student> selectedStudent = studentRepository.findById(id);
        boolean isUpdated = false;
        if (selectedStudent.isPresent()) {
            Student updatingStudent = selectedStudent.get();
            if (student.getName() != null && !student.getName().equals(updatingStudent.getName())) {
                updatingStudent.setName(student.getName());
                isUpdated = true;
            }
            if (student.getAddress() != null && !student.getAddress().equals(updatingStudent.getAddress())) {
                updatingStudent.setAddress(student.getAddress());
                isUpdated = true;
            }
            if (student.getSkills() != null && !student.getSkills().equals(updatingStudent.getSkills())) {
                updatingStudent.setSkills(student.getSkills());
                isUpdated = true;
            }
            if (student.getGender() != null && !student.getGender().equals(updatingStudent.getGender())) {
                updatingStudent.setGender(student.getGender());
                isUpdated = true;
            }
            if (isUpdated) {
                studentRepository.save(updatingStudent);
                return new StudentResponse
                        .Builder()
                        .success(true)
                        .message("Student details updated succesfully")
                        .build();
            } else {
                return new StudentResponse.Builder().success(false).message("No changes found").build();
            }
        }
        return new StudentResponse
                .Builder()
                .success(false)
                .message("There is no student with id " + id)
                .build();

    }

    @Override
    public List<Student> getMaleStudentsOnly(String data) {
        if(data.equals("male")){
            return studentRepository.findByGender("Male");
        }
        else if (data.equals("female")){
            return studentRepository.findByGender("Female");
        }
        else return List.of();
    }
}

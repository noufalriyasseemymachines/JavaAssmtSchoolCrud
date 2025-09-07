package com.example.StudentCrudWithDb.repository;

import com.example.StudentCrudWithDb.model.Student;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends MongoRepository<Student,String> {
    List<Student> findByGender(String gender);
}

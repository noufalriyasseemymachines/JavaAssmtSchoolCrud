package com.example.StudentCrudWithDb.repository;

import com.example.StudentCrudWithDb.model.StudentClass;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClassRepository extends MongoRepository<StudentClass,String> {
    boolean existsByClassName(String className);
    boolean existsByClassTeacherId(String classTeacherId);
}

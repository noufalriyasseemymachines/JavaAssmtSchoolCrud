package com.example.StudentCrudWithDb.repository;

import com.example.StudentCrudWithDb.model.Subject;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface SubjectRepository extends MongoRepository<Subject,String> {
    boolean existsByName(String name);

}

package com.example.StudentCrudWithDb.repository;

import com.example.StudentCrudWithDb.model.Teacher;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeacherRepository extends MongoRepository<Teacher,String>{
    @Query("{'name':{$regex:?0,$options:'i'}}")
    List<Teacher> findTeacherByName(String name);
}

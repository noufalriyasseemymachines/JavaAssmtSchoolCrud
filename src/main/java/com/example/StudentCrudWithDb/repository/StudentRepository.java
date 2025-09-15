package com.example.StudentCrudWithDb.repository;

import com.example.StudentCrudWithDb.model.Student;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends MongoRepository<Student,String> {
    List<Student> findByGender(String gender);
    boolean existsByRank(Integer rank);
    List<Student> findTop3ByOrderByRankAsc();
    @Query("{'name':{$regex:?0,$options:'i'}}")
    List<Student> findStudentByNameIgnoreCase(String name);
}

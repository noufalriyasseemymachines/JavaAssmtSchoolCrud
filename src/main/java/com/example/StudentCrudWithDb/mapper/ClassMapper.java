package com.example.StudentCrudWithDb.mapper;

import com.example.StudentCrudWithDb.dto.ClassDto;
import com.example.StudentCrudWithDb.model.StudentClass;
import org.springframework.stereotype.Component;

@Component
public class ClassMapper {
    public StudentClass toEntity(ClassDto classDto){
        StudentClass studentClass=new StudentClass();
        studentClass.setClassName(classDto.getClassName());
        studentClass.setClassTeacherId(classDto.getClassTeacherId());
        return studentClass;
    }
    public ClassDto toDto(StudentClass studentClass){
        ClassDto classDto=new ClassDto();
        classDto.setClassName(studentClass.getClassName());
        classDto.setClassTeacherId(studentClass.getClassTeacherId());
        return classDto;
    }
}

package com.example.StudentCrudWithDb.mapper;

import com.example.StudentCrudWithDb.dto.TeacherDto;
import com.example.StudentCrudWithDb.model.Teacher;
import org.springframework.stereotype.Component;

@Component
public class TeacherMapper {
    public Teacher toEntity(TeacherDto teacherDto){
        if(teacherDto==null) return null;
        Teacher teacher=new Teacher();
        teacher.setName(teacherDto.getName());
        teacher.setSubject(teacherDto.getSubject());
        teacher.setExperience(teacherDto.getExperience());
        return teacher;
    }

    public TeacherDto toDto(Teacher teacher){
        if(teacher==null) return null;
        TeacherDto teacherDto=new TeacherDto();
        teacherDto.setName(teacher.getName());
        teacherDto.setSubject(teacher.getSubject());
        return teacherDto;
    }
}

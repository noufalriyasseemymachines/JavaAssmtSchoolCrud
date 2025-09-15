package com.example.StudentCrudWithDb.service;

import com.example.StudentCrudWithDb.dto.TeacherDto;
import com.example.StudentCrudWithDb.mapper.TeacherMapper;
import com.example.StudentCrudWithDb.model.Teacher;
import com.example.StudentCrudWithDb.repository.TeacherRepository;
import com.example.StudentCrudWithDb.response.StudentResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TeacherServiceImpl implements TeacherService {

    private TeacherMapper teacherMapper;
    private TeacherRepository teacherRepository;

    public TeacherServiceImpl(TeacherMapper teacherMapper, TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
        this.teacherMapper = teacherMapper;
    }

    @Override
    public StudentResponse addTeacher(TeacherDto teacherDto) {
        teacherRepository.save(teacherMapper.toEntity(teacherDto));
        return new StudentResponse
                .Builder()
                .success(true)
                .message(teacherDto.getName() + " added succesfully")
                .build();

    }

    @Override
    public StudentResponse getAllTeachers() {
        List<Teacher> teacher = teacherRepository.findAll();
        return new StudentResponse
                .Builder()
                .success(true)
                .message("Teachers fetched succesfully")
                .data(teacher)
                .build();
    }

    @Override
    public StudentResponse addTeachersList(List<TeacherDto> teachersList) {
        List<Teacher> teachers = teachersList.stream().map(teacher -> teacherMapper.toEntity(teacher)).toList();
        teacherRepository.saveAll(teachers);
        return new StudentResponse
                .Builder()
                .success(true)
                .message("Teachers added succesfully")
                .build();
    }

    @Override
    public StudentResponse getTeacherById(String id) {
        return teacherRepository.findById(id).map(teacher -> new StudentResponse
                .Builder().success(true)
                .message("Teacher found succesfully")
                .data(teacher).build())
                .orElseGet(() -> new StudentResponse
                        .Builder()
                        .success(false)
                        .message("There is no teacher found with id " + id)
                        .build());
    }

    @Override
    public StudentResponse deleteTeacherById(String id) {
        if(teacherRepository.existsById(id)){
            teacherRepository.deleteById(id);
            return new StudentResponse.Builder().success(true).message("Teacher with id "+id +" deleted succesfully").build();
        }
        else return new StudentResponse.Builder().success(false).message("No teacher were found with id "+id).build();
    }

    @Override
    public StudentResponse updateTeacherById(TeacherDto teacherUpdateDto,String id) {
        return teacherRepository.findById(id).map(existingTeacher -> {
            existingTeacher.setName(teacherUpdateDto.getName());
            existingTeacher.setSubject(teacherUpdateDto.getSubject());
            existingTeacher.setExperience(teacherUpdateDto.getExperience());

            teacherRepository.save(existingTeacher);
            return new StudentResponse.Builder().success(true).message("Teacher updated succesfully").build();
        }).orElseGet(()->new StudentResponse.Builder().success(false).message("No teacher were found with id "+id).build());
    }

    @Override
    public List<Teacher> searchTeacherByName(String name) {
        List<Teacher> teacherList=teacherRepository.findTeacherByName(name);
        if(teacherList.isEmpty()){
            return new ArrayList<>();
        }
        return teacherList;
    }
}
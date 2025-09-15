package com.example.StudentCrudWithDb.service;

import com.example.StudentCrudWithDb.dto.ClassDto;
import com.example.StudentCrudWithDb.mapper.ClassMapper;
import com.example.StudentCrudWithDb.model.StudentClass;
import com.example.StudentCrudWithDb.repository.ClassRepository;
import com.example.StudentCrudWithDb.repository.TeacherRepository;
import com.example.StudentCrudWithDb.response.StudentResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClassServiceImpl implements ClassService  {
    private ClassRepository classRepository;
    private TeacherRepository teacherRepository;
    ClassMapper classMapper;
    public ClassServiceImpl(ClassRepository classRepository,TeacherRepository teacherRepository,ClassMapper classMapper){
        this.classRepository=classRepository;
        this.teacherRepository=teacherRepository;
        this.classMapper=classMapper;
    }
    @Override
    public StudentResponse addClass(ClassDto classDto) {
        if(!teacherRepository.existsById(classDto.getClassTeacherId())){
            return new StudentResponse.Builder().success(false).message("No teacher were found with id "+classDto.getClassTeacherId()).build();
        }
        if(classRepository.existsByClassTeacherId(classDto.getClassTeacherId())){
            return new StudentResponse.Builder().success(false).message("Same Teacher is already present").build();
        }
        if (classRepository.existsByClassName(classDto.getClassName())) {
            return new StudentResponse.Builder().success(false).message("Same class already present").build();
        }
        classRepository.save(classMapper.toEntity(classDto));
        return new StudentResponse.Builder().success(true).message("Class added succesfully").build();
    }

    @Override
    public StudentResponse getClasses() {
        List<StudentClass> studentClasses=classRepository.findAll();
        return new StudentResponse.Builder().success(true).message("Classes fetched succesfully").data(studentClasses).build();
    }

    @Override
    public StudentResponse getClassById(String id) {
        return  classRepository.findById(id)
                .map(studentClass -> new StudentResponse
                        .Builder()
                        .success(true)
                        .message("Class fetched succesfully")
                        .data(studentClass)
                        .build())
                .orElseGet(()->new StudentResponse
                        .Builder()
                        .success(false)
                        .message("No class found with id "+id)
                        .build());
    }

    @Override
    public StudentResponse deleteClassById(String id) {
        if(classRepository.existsById(id)){
            classRepository.deleteById(id);
            return new StudentResponse.Builder().success(true).message("Class with id "+id+" deleted succesfully").build();
        }
        return new StudentResponse.Builder().success(false).message("No class were found with id "+id).build();
    }

    @Override
    public StudentResponse updateClassById(String id, ClassDto classDto) {
        return classRepository.findById(id).map(selectClass ->{
            if(!teacherRepository.existsById(classDto.getClassTeacherId())){
                return new StudentResponse.Builder().success(false).message("No teacher were found with id "+id).build();
            }
            if(classRepository.existsByClassName(classDto.getClassName())){
                return new StudentResponse.Builder().success(false).message("Same class name already present").build();
            }
            if(classRepository.existsByClassTeacherId(classDto.getClassTeacherId())){
                return new StudentResponse.Builder().success(false).message("Same teacher present for another class").build();
            }
            selectClass.setClassName(classDto.getClassName());
            selectClass.setClassTeacherId(classDto.getClassTeacherId());
            classRepository.save(selectClass);
            return new StudentResponse.Builder().success(true).message("Class updated succesfully").build();
        } ).orElseGet(()->new StudentResponse.Builder().success(true).message("No class were found with id "+id).build());

    }
}

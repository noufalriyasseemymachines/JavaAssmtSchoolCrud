package com.example.StudentCrudWithDb.service;

import com.example.StudentCrudWithDb.dto.SubjectDto;
import com.example.StudentCrudWithDb.model.Student;
import com.example.StudentCrudWithDb.model.Subject;
import com.example.StudentCrudWithDb.model.Teacher;
import com.example.StudentCrudWithDb.repository.SubjectRepository;
import com.example.StudentCrudWithDb.repository.TeacherRepository;
import com.example.StudentCrudWithDb.response.StudentResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Optional;

@Service
public class SubjectServiceImpl implements SubjectService{
    @Autowired
    private SubjectRepository subjectRepository;
    @Autowired
    private TeacherRepository teacherRepository;
    @Override
    public StudentResponse addSubject(SubjectDto subjectDto) {
        Optional<Teacher> selectedTeacher=teacherRepository.findById(subjectDto.getAssignedTeacherId());
        if(selectedTeacher.isPresent()){
            Teacher teacher=selectedTeacher.get();
            if(subjectRepository.existsByName(subjectDto.getName())){
                return new StudentResponse.Builder().success(false).message("Subject with same name already present").build();
            }
            if(!teacher.getSubject().equals(subjectDto.getName())){
                return new StudentResponse.Builder().success(false).message("This teacher is not assigned to take this subject,please chose another teacher").build();
            }
            Subject subject=new Subject();
            subject.setName(subjectDto.getName());
            subject.setAssignedTeacherId(subjectDto.getAssignedTeacherId());
            subjectRepository.save(subject);
            return new StudentResponse.Builder().success(true).message("Subject added succesfully").data(subjectDto).build();
        }else {
            return new StudentResponse.Builder().success(false).message("No teacher were present with id "+subjectDto.getAssignedTeacherId()).build();
        }

    }

    @Override
    public StudentResponse getSubjects() {
        List<Subject> subjectList=subjectRepository.findAll();
        return new StudentResponse.Builder().success(true).message("Subjects fetched succesfully").data(subjectList).build();

    }

    @Override
    public StudentResponse getSubjectById(String id) {
        return subjectRepository.findById(id).map(subject -> {
            return new StudentResponse.Builder().success(true).message("Subject fetched succesfully").data(subject).build();
        }).orElseGet(()->new StudentResponse.Builder().success(false).message("No subject were found with id "+id).build());
    }

    @Override
    public StudentResponse deleteStudentById(String id) {
        if(subjectRepository.existsById(id)){
            subjectRepository.deleteById(id);
            return new StudentResponse.Builder().success(true).message("Subject with id "+id +" deleted succesfully").build();
        }
        return new StudentResponse.Builder().success(false).message("No subject were found with id "+id).build();
    }


}

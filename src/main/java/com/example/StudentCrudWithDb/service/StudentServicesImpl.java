package com.example.StudentCrudWithDb.service;
import com.example.StudentCrudWithDb.dto.StudentBasicDto;
import com.example.StudentCrudWithDb.dto.StudentDto;
import com.example.StudentCrudWithDb.mapper.StudentMapper;
import com.example.StudentCrudWithDb.model.Address;
import com.example.StudentCrudWithDb.model.Student;
import com.example.StudentCrudWithDb.model.StudentClass;
import com.example.StudentCrudWithDb.repository.ClassRepository;
import com.example.StudentCrudWithDb.repository.StudentRepository;
import com.example.StudentCrudWithDb.response.StudentResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class StudentServicesImpl implements StudentService {
    private final StudentMapper studentMapper;
//    private final StudentRepository studentRepository;
    @Autowired
    private StudentRepository studentRepository; //field injection
    @Autowired
    private ClassRepository classRepository;
    public StudentServicesImpl(StudentMapper studentMapper){ //constructor injection
        this.studentMapper=studentMapper;
    }
//    public StudentServicesImpl(StudentMapper studentMapper,StudentRepository studentRepository){ // this is also fine,and this is the best method,use constructor injection over field injection
//        //because its final that is immutable
//        this.studentRepository=studentRepository;
//        this.studentMapper=studentMapper;
//    }



    @Override
    public StudentResponse addStudent(StudentDto studentDto) {
        Student student=studentMapper.toEntity(studentDto);
            if (studentRepository.existsByRank(student.getRank())) {
                return new StudentResponse.Builder().success(false).message("Same rank already exists").build();
            }
            if(!classRepository.existsById(studentDto.getStudentClassId())){
                return new StudentResponse.Builder().success(false).message("Class is is invalid").build();
            }
            studentRepository.save(student);
            return new StudentResponse
                    .Builder()
                    .success(true)
                    .message("student added succesfully")
                    .data(student)
                    .build();
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public List<StudentBasicDto> getStudentsBasicDetails() {
        List<Student> studentsList=studentRepository.findAll();
        return studentsList.stream().map(student -> studentMapper.toBasicDto(student)).toList();
    }
    @Override
    public Student getStudentById(String id) {
        return studentRepository.findById(id).orElse(null);
    }

    @Override
    public StudentResponse updateStudentById(StudentDto student,String id) {
        Student selectedStudent=studentRepository.findById(id).orElse(null);
        if(selectedStudent==null){
            return new StudentResponse.Builder().success(false).message("There is no student with id "+id).build();
        }
        if(!classRepository.existsById(student.getStudentClassId())){
            return new StudentResponse.Builder().success(false).message("Class is invalid").build();

        }
        selectedStudent.setName(student.getName());
        selectedStudent.setSkills(student.getSkills());
        selectedStudent.setGender(student.getGender());
        selectedStudent.setRank(student.getRank());
        selectedStudent.setStudentClassId(student.getStudentClassId());

        if(student.getAddress() !=null){
            Address address=new Address();
            address.setHouseNumber(student.getAddress().getHouseNumber());
            address.setLandMark(student.getAddress().getLandMark());
            address.setCity(student.getAddress().getCity());
            address.setPinCode(student.getAddress().getPinCode());
            selectedStudent.setAddress(address);
        }
        studentRepository.save(selectedStudent);
        return new StudentResponse.Builder().success(true).message("Student updated succesfully").build();
    }

    @Override
    public List<Student> getFirstRankedStudentsFomEachClass() {
        List<Student> studentsList=studentRepository.findAll();
        List<StudentClass> classList=classRepository.findAll();

        Map<String,List<Student>> groupedByClass=studentsList.stream().collect(Collectors.groupingBy(Student::getStudentClassId));
        List<Student> topStudents=new ArrayList<>();

        for(StudentClass cls : classList){
            List<Student> classStudents=groupedByClass.getOrDefault(cls.getId(),new ArrayList<>());

            if(!classStudents.isEmpty()){
                Student topStudent=classStudents.stream().min(Comparator.comparingInt(Student::getRank)).get();

                topStudents.add(topStudent);
            }

        }
        return topStudents;
    }

    @Override
    public List<Student> getStudentByName(String name) {
       List<Student> student= studentRepository.findStudentByNameIgnoreCase(name);
       if(student.isEmpty()){
           return new ArrayList<>();
       }
       return student;
    }


    @Override
    public StudentResponse deleteStudentById(String id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return new StudentResponse
                    .Builder()
                    .success(true)
                    .message("student deleted succesfully with id " + id)
                    .build();
        }
        return new StudentResponse
                .Builder()
                .success(false)
                .message("there is no student with id " + id)
                .build();
    }


    @Override
    public List<Student> getStudentByGender(String data) {
        if (data.equals("male")) {
            return studentRepository.findByGender("Male");
        } else if (data.equals("female")) {
            return studentRepository.findByGender("Female");
        } else return List.of();
    }

    @Override
    public List<Student> getTop3Students() {
           return studentRepository.findTop3ByOrderByRankAsc();
        }
}

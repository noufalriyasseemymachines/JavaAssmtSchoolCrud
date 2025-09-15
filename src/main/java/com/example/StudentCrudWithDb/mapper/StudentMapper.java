package com.example.StudentCrudWithDb.mapper;

import com.example.StudentCrudWithDb.dto.AddressDto;
import com.example.StudentCrudWithDb.dto.StudentBasicDto;
import com.example.StudentCrudWithDb.dto.StudentDto;
import com.example.StudentCrudWithDb.model.Address;
import com.example.StudentCrudWithDb.model.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {
    public Student toEntity(StudentDto dto){
        if(dto==null) return null;
        Student student=new Student();
        student.setName(dto.getName());
        student.setSkills(dto.getSkills());
        student.setGender(dto.getGender());
        student.setRank(dto.getRank());

        //Whenever your DTO contains another DTO (like AddressDto),
        //you also need to map it into the corresponding entity object (Address).

        if(dto.getAddress() !=null){
            Address address=new Address();
            address.setHouseNumber(dto.getAddress().getHouseNumber());
            address.setLandMark(dto.getAddress().getLandMark());
            address.setCity(dto.getAddress().getCity());
            address.setPinCode(dto.getAddress().getPinCode());
            student.setAddress(address);
        }
        return student;
    }
    public StudentDto toDto(Student entity){
        StudentDto studentDto=new StudentDto();
        studentDto.setName(entity.getName());
        studentDto.setSkills(entity.getSkills());
        studentDto.setGender(entity.getGender());
        studentDto.setRank(entity.getRank());
        if(entity.getAddress() !=null){
            AddressDto addressDto=new AddressDto();
            addressDto.setHouseNumber(entity.getAddress().getHouseNumber());
            addressDto.setLandMark(entity.getAddress().getLandMark());
            addressDto.setCity(entity.getAddress().getCity());
            addressDto.setPinCode(entity.getAddress().getPinCode());
            studentDto.setAddress(addressDto);
        }
        return studentDto;
    }

    public StudentBasicDto toBasicDto(Student entity){
        if(entity ==null) return null;
        StudentBasicDto studentBasicDto=new StudentBasicDto();
        studentBasicDto.setName(entity.getName());
        studentBasicDto.setGender(entity.getGender());
        studentBasicDto.setSkills(entity.getSkills());
        return studentBasicDto;
    }

}

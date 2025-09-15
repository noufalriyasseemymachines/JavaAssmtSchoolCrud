package com.example.StudentCrudWithDb.dto;

import lombok.Data;

import java.util.List;
@Data
public class StudentBasicDto {
    private String name;
    private String gender;
    private List<String> skills;
}

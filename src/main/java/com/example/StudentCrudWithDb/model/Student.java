package com.example.StudentCrudWithDb.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;
@Document(collection = "students")
@Data
public class Student {
    @Id
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private String id;
    private String name;
    private Address address ;
    private List<String> skills;
    private String gender;
    private Integer rank;
    private String studentClassId;
}

package com.example.StudentCrudWithDb.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;
@Data
public class StudentDto {
    @NotBlank(message = "Name is required")
    private String name;
    @Valid
    @NotNull(message = "Address is required")
    private AddressDto address;
    @NotEmpty(message = "Skill is required")
    private List<@NotBlank(message = "Skill cannot be empty") String> skills;
    @NotBlank(message = "Gender is required")
    private String gender;
    @NotNull(message = "Rank is required")
    @Min(value = 1,message = "Rank should be greater than 1")
    private Integer rank;
    @NotBlank(message = "Class is mandatory")
    private String studentClassId;
}

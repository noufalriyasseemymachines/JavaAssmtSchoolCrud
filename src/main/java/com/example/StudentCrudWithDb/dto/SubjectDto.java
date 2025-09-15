package com.example.StudentCrudWithDb.dto;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SubjectDto {
    @NotBlank
    private String name;
    @NotBlank
    private String assignedTeacherId;
}

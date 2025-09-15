package com.example.StudentCrudWithDb.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ClassDto {
    @NotBlank(message = "Class name is required")
    private String className;
    @NotBlank(message = "class teacher id is required")
    private String classTeacherId;
}

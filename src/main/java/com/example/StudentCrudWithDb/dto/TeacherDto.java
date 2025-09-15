package com.example.StudentCrudWithDb.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TeacherDto {
    @NotBlank(message = "Name is required")
    private String name;
    @NotBlank(message = "Subject is required")
    private String subject;
    @NotNull(message = "Experience is required")
    @Min(value = 0,message = "If you are fresher chose 0")
    private Integer experience;
}

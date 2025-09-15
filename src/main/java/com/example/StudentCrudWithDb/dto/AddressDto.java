package com.example.StudentCrudWithDb.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class AddressDto {
    @NotBlank(message = "House number is required")
    private String houseNumber;
    @NotBlank(message = "LandMark is required")
    private String landMark;
    @NotBlank(message = "City is required")
    private String city;
    @NotNull(message = "pincode is required")
    @Positive(message = "pincode must be a positive value")
    private Integer pinCode;
}

package com.example.StudentCrudWithDb.model;

import lombok.Data;

@Data
public class Address {
    private String houseNumber;
    private String landMark;
    private String city;
    private Integer pinCode;
}

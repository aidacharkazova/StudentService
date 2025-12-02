package com.example.studentservice.dto;

import lombok.Data;

@Data
public class StudentDto {
    private Long id;
    private String name;
    private String surname;
    private int age;
}

package com.example.school_management_system.dto;

import jakarta.validation.constraints.*;

import lombok.*;

@Getter
@Setter
public class StudentDto {


    @NotBlank
    private String name;


    @Email
    private String email;


}

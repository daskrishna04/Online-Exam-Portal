package com.skr.student_management.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class StudentDto {


    @NotBlank(message = "enter the correct student name")
    private String StudentName;
    private String Email;
    private String PhoneNumber;
}

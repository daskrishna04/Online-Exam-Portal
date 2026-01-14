package com.skr.student_management.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "stu_seq")
    @SequenceGenerator(initialValue = 1,allocationSize = 1,name = "stu_seq")
    private int studentId;
    private String StudentName;
    private String Email;
    private String PhoneNumber;


}

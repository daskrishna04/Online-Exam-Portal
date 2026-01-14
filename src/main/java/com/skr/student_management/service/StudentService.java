package com.skr.student_management.service;

import com.skr.student_management.dto.StudentDto;
import com.skr.student_management.entity.Student;
import com.skr.student_management.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentService {

    public final StudentRepository studentRepository;

    public Student save(StudentDto studentDto) {
        Student student =Student.builder().StudentName(studentDto.getStudentName())
                .Email(studentDto.getEmail()).PhoneNumber(studentDto.getPhoneNumber()).build();
        studentRepository.save(student);
        return student;


    }
}

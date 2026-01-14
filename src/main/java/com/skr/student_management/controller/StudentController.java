package com.skr.student_management.controller;


import com.skr.student_management.dto.StudentDto;
import com.skr.student_management.entity.Student;
import com.skr.student_management.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/student")
public class StudentController {

    private  final StudentService studentService;


    @PostMapping("/save")
    public ResponseEntity<Student> save(@RequestBody StudentDto studentDto) {

       Student student= studentService.save(studentDto);
       return ResponseEntity.ok(student);

    }

}

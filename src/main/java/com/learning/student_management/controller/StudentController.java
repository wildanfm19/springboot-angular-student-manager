package com.learning.student_management.controller;

import com.learning.student_management.dto.ResponseDTO;
import com.learning.student_management.dto.StudentDTO;
import com.learning.student_management.dto.StudentResponseDTO;
import com.learning.student_management.services.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;


    @GetMapping("/all")
    public ResponseEntity<ResponseDTO> getAllStudents (){
        StudentResponseDTO studentResponseDTO = studentService.getAllStudents();
        return ResponseEntity.ok(ResponseDTO.builder()
                .statusCode("200")
                .statusMessage("Success")
                .data(studentResponseDTO)
                .build());
    }

    @PostMapping("/add")
    public ResponseEntity<ResponseDTO> addStudent(@RequestBody StudentDTO studentDTO){
        StudentDTO newStudent = studentService.addStudent(studentDTO);
        return ResponseEntity.ok(ResponseDTO.builder()
                .statusCode("200")
                .statusMessage("Success")
                .data(newStudent)
                .build());
    }
}

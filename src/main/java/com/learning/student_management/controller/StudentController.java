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

    @PutMapping("/{studentId}")
    public ResponseEntity<ResponseDTO> updateStudent(@RequestBody StudentDTO studentDTO , @PathVariable Long studentId){
        StudentDTO updatedStudent = studentService.updateStudent(studentId , studentDTO);
        return ResponseEntity.ok(ResponseDTO.builder()
                .statusCode("200")
                .statusMessage("Success")
                .data(updatedStudent)
                .build());
    }

    @DeleteMapping("/{studentId}")
    public ResponseEntity<ResponseDTO> deleteStudentById(@PathVariable Long studentId){
        StudentDTO deletedStudent = studentService.deleteStudentById(studentId);
        return ResponseEntity.ok(ResponseDTO.builder()
                .statusCode("200")
                .statusMessage("Student with id " + studentId + " deleted successfully")
                .data(deletedStudent)
                .build());

    }
}

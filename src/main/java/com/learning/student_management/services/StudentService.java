package com.learning.student_management.services;

import com.learning.student_management.dto.StudentDTO;
import com.learning.student_management.dto.StudentResponseDTO;

public interface StudentService {
    StudentResponseDTO getAllStudents();

    StudentDTO addStudent(StudentDTO studentDTO);

    StudentDTO updateStudent(Long studentId, StudentDTO studentDTO);

    StudentDTO deleteStudentById(Long studentId);
}

package com.learning.student_management.services;

import com.learning.student_management.dto.StudentDTO;
import com.learning.student_management.dto.StudentResponseDTO;
import com.learning.student_management.entity.Student;
import com.learning.student_management.repositories.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements  StudentService{

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;


    @Override
    public StudentResponseDTO getAllStudents() {
        List<Student> students = studentRepository.findAll();
        List<StudentDTO> studentDTOS = students.stream()
                .map(student -> modelMapper.map(student , StudentDTO.class))
                .toList();
        return StudentResponseDTO.builder()
                .studentDTOS(studentDTOS)
                .build();
    }
}

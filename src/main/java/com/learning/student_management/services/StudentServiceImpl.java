package com.learning.student_management.services;

import com.learning.student_management.dto.StudentDTO;
import com.learning.student_management.dto.StudentResponseDTO;
import com.learning.student_management.entity.Student;
import com.learning.student_management.exception.ApiException;
import com.learning.student_management.exception.ResourceNotFoundException;
import com.learning.student_management.repositories.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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

    @Override
    public StudentDTO addStudent(StudentDTO studentDTO) {
        Student student = modelMapper.map(studentDTO, Student.class);
        Student savedStudent = studentRepository.save(student);
        return modelMapper.map(savedStudent, StudentDTO.class);
    }

    @Override
    public StudentDTO updateStudent(Long studentId, StudentDTO studentDTO) {
       Student student = studentRepository.findById(studentId)
               .orElseThrow(() -> new ResourceNotFoundException("Student" , "id" , studentId));

       student.setName(studentDTO.getName());
       student.setEmail(studentDTO.getEmail());

       Student updatedStudent = studentRepository.save(student);

       return modelMapper.map(updatedStudent, StudentDTO.class);

    }

    @Override
    public StudentDTO deleteStudentById(Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student" , "id" , studentId));

        StudentDTO studentDTO = modelMapper.map(student , StudentDTO.class);

        studentRepository.delete(student);

        return studentDTO;
    }
}

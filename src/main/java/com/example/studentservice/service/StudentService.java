package com.example.studentservice.service;

import com.example.studentservice.dto.StudentDto;
import com.example.studentservice.model.Student;
import com.example.studentservice.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor // Constructor injection üçün
public class StudentService {

    private final StudentRepository repository;

    // CREATE
    public StudentDto saveStudent(StudentDto dto) {
        Student student = Student.builder()
                .name(dto.getName())
                .surname(dto.getSurname())
                .age(dto.getAge())
                .build();
        Student saved = repository.save(student);
        dto.setId(saved.getId());
        return dto;
    }

    // READ (All)
    public List<StudentDto> getAllStudents() {
        return repository.findAll().stream().map(student -> {
            StudentDto dto = new StudentDto();
            dto.setId(student.getId());
            dto.setName(student.getName());
            dto.setSurname(student.getSurname());
            dto.setAge(student.getAge());
            return dto;
        }).collect(Collectors.toList());
    }

    // READ (One)
    public StudentDto getStudentById(Long id) {
        Student student = repository.findById(id).orElseThrow(() -> new RuntimeException("Tələbə tapılmadı"));
        StudentDto dto = new StudentDto();
        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setSurname(student.getSurname());
        dto.setAge(student.getAge());
        return dto;
    }

    // UPDATE
    public StudentDto updateStudent(Long id, StudentDto dto) {
        Student student = repository.findById(id).orElseThrow();
        student.setName(dto.getName());
        student.setSurname(dto.getSurname());
        student.setAge(dto.getAge());
        repository.save(student);
        dto.setId(id);
        return dto;
    }

    // DELETE
    public void deleteStudent(Long id) {
        repository.deleteById(id);
    }
}
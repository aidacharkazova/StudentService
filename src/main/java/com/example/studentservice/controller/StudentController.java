package com.example.studentservice.controller;

import com.example.studentservice.dto.StudentDto;
import com.example.studentservice.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService service;

    @PostMapping
    public StudentDto create(@RequestBody StudentDto dto) {
        return service.saveStudent(dto);
    }

    @GetMapping
    public List<StudentDto> getAll() {
        return service.getAllStudents();
    }

    @GetMapping("/{id}")
    public StudentDto getOne(@PathVariable Long id) {
        return service.getStudentById(id);
    }

    @PutMapping("/{id}")
    public StudentDto update(@PathVariable Long id, @RequestBody StudentDto dto) {
        return service.updateStudent(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteStudent(id);
    }
}
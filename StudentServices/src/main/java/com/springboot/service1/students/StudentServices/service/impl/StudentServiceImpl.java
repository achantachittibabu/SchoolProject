package com.springboot.service1.students.StudentServices.service.impl;

import com.springboot.service1.students.StudentServices.dto.StudentDto;
import com.springboot.service1.students.StudentServices.model.Student;
import com.springboot.service1.students.StudentServices.repository.StudentRepository;
import com.springboot.service1.students.StudentServices.service.StudentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;

    public StudentServiceImpl(StudentRepository repository) {
        this.repository = repository;
    }

    @Override
    public StudentDto createStudent(StudentDto studentDto) {
        // check for existing email
        repository.findByEmail(studentDto.getEmail()).ifPresent(s -> {
            throw new IllegalArgumentException("email already in use");
        });
        Student saved = repository.save(studentDto.toEntity());
        return StudentDto.fromEntity(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public StudentDto getStudentById(Long id) {
        return repository.findById(id).map(StudentDto::fromEntity)
                .orElseThrow(() -> new IllegalArgumentException("student not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentDto> getAllStudents() {
        return repository.findAll().stream().map(StudentDto::fromEntity).collect(Collectors.toList());
    }

    @Override
    public StudentDto updateStudent(Long id, StudentDto studentDto) {
        Student existing = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("student not found"));
        // if email changed, ensure uniqueness
        if (!Objects.equals(existing.getEmail(), studentDto.getEmail())) {
            repository.findByEmail(studentDto.getEmail()).ifPresent(s -> {
                throw new IllegalArgumentException("email already in use");
            });
        }
        existing.setFirstName(studentDto.getFirstName());
        existing.setLastName(studentDto.getLastName());
        existing.setEmail(studentDto.getEmail());
        existing.setAge(studentDto.getAge());
        Student saved = repository.save(existing);
        return StudentDto.fromEntity(saved);
    }

    @Override
    public void deleteStudent(Long id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("student not found");
        }
        repository.deleteById(id);
    }
}


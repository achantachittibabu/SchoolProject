package com.springboot.service1.students.StudentServices.controller;

import com.springboot.service1.students.StudentServices.dto.StudentDto;
import com.springboot.service1.students.StudentServices.dto.StudentInfoDto;
import com.springboot.service1.students.StudentServices.service.StudentInfoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/studentinfo")
public class StudentInfoController {

    private final StudentInfoService service;

    public StudentInfoController(StudentInfoService service) {
        this.service = service;
    }

    @PostMapping("/save")
    public ResponseEntity<StudentInfoDto> create(@Valid @RequestBody StudentInfoDto dto) {
        StudentInfoDto created = service.save(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{uid}")
    public ResponseEntity<StudentInfoDto> getByUid(@PathVariable UUID uid) {
        StudentInfoDto dto = service.findByUid(uid);
        return ResponseEntity.ok(dto);
    }

    @PutMapping("/{uid}")
    public ResponseEntity<StudentInfoDto> update(@PathVariable UUID uid, @Valid @RequestBody StudentInfoDto dto) {
        StudentInfoDto updated = service.update(uid, dto);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/list")
    public ResponseEntity<List<StudentInfoDto>> listStudents() {

        try {
            List<StudentInfoDto> list = service.getAllStudents();

            return ResponseEntity.ok(list);
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }
}


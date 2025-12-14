
package com.springboot.service1.students.StudentServices.controller;

import com.springboot.service1.students.StudentServices.dto.StudentDto;
import com.springboot.service1.students.StudentServices.service.StudentService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class studentController {

    private static final Logger logger = LoggerFactory.getLogger(studentController.class);

    private final StudentService studentService;

    public studentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/save")
    public ResponseEntity<StudentDto> createStudent(@Valid @RequestBody StudentDto dto) {
        logger.info("POST /api/students/save - create request for studentID={}", dto == null ? "null" : dto.getId());
        logger.debug("Create request body: {}", dto);
        try {
            StudentDto created = studentService.createStudent(dto);
            logger.info("Student created: {}", created);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (Exception e) {
            logger.error("Error creating student (studentID={}): {}", dto == null ? "null" : dto.getId(), e.getMessage(), e);
            throw e;
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDto> getStudent(@PathVariable Long id) {
        logger.info("GET /api/students/{} - fetch student", id);
        try {
            StudentDto dto = studentService.getStudentById(id);
            logger.debug("Fetched student: {}", dto);
            return ResponseEntity.ok(dto);
        } catch (Exception e) {
            logger.error("Error fetching student id={}: {}", id, e.getMessage(), e);
            throw e;
        }
    }

    @GetMapping("/list")
    public ResponseEntity<List<StudentDto>> listStudents() {
        logger.info("GET /api/students/list - list students");
        try {
            List<StudentDto> list = studentService.getAllStudents();
            logger.debug("Students returned: count={}", list == null ? 0 : list.size());
            return ResponseEntity.ok(list);
        } catch (Exception e) {
            logger.error("Error listing students: {}", e.getMessage(), e);
            throw e;
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDto> updateStudent(@PathVariable Long id, @Valid @RequestBody StudentDto dto) {
        logger.info("PUT /api/students/{} - update request", id);
        logger.debug("Update request body: {}", dto);
        try {
            StudentDto updated = studentService.updateStudent(id, dto);
            logger.info("Student updated id={}", id);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            logger.error("Error updating student id={}: {}", id, e.getMessage(), e);
            throw e;
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        logger.info("DELETE /api/students/{} - delete request", id);
        try {
            studentService.deleteStudent(id);
            logger.info("Student deleted id={}", id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            logger.error("Error deleting student id={}: {}", id, e.getMessage(), e);
            throw e;
        }
    }
}
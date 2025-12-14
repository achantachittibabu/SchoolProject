package com.springboot.service1.students.StudentServices.service;

import com.springboot.service1.students.StudentServices.dto.StudentInfoDto;

import java.util.List;
import java.util.UUID;

public interface StudentInfoService  {
    StudentInfoDto save(StudentInfoDto dto);
    StudentInfoDto findByUid(UUID uid);
    StudentInfoDto update(UUID uid, StudentInfoDto dto);

    List<StudentInfoDto> getAllStudents();
}


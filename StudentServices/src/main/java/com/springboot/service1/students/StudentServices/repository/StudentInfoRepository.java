package com.springboot.service1.students.StudentServices.repository;

import com.springboot.service1.students.StudentServices.model.StudentInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface StudentInfoRepository extends JpaRepository<StudentInfo, UUID> {
    Optional<StudentInfo> findByStudentID(String studentID);
}


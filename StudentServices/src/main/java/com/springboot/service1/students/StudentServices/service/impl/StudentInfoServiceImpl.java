package com.springboot.service1.students.StudentServices.service.impl;

import com.springboot.service1.students.StudentServices.dto.StudentInfoDto;
import com.springboot.service1.students.StudentServices.model.StudentInfo;
import com.springboot.service1.students.StudentServices.repository.StudentInfoRepository;
import com.springboot.service1.students.StudentServices.service.StudentInfoService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;
import java.util.List;
import java.util.UUID;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

@Service
@Transactional
public class StudentInfoServiceImpl implements StudentInfoService {

    private final StudentInfoRepository repository;
    private static final SecureRandom RANDOM = new SecureRandom();

    public StudentInfoServiceImpl(StudentInfoRepository repository) {
        this.repository = repository;
    }

    @Override
    public StudentInfoDto save(StudentInfoDto dto) {
        // basic mapping and check for unique StudentID
        repository.findByStudentID(dto.getStudentID()).ifPresent(s -> {
            throw new IllegalArgumentException("StudentID already exists");
        });
        // validate password confirmation if provided
        if (dto.getPassword() == null || dto.getPassword().isBlank()) {
            throw new IllegalArgumentException("password is required");
        }
        if (dto.getConfirmPassword() == null || !dto.getPassword().equals(dto.getConfirmPassword())) {
            throw new IllegalArgumentException("password and confirmPassword do not match");
        }

        StudentInfo entity = toEntity(dto);
        // hash password before saving using PBKDF2
        entity.setPassword(hashPassword(dto.getPassword()));
        // never persist confirmPassword
        entity.setConfirmPassword(null);

        StudentInfo saved = repository.save(entity);
        return toDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public StudentInfoDto findByUid(UUID uid) {
        StudentInfo s = repository.findById(uid).orElseThrow(() -> new IllegalArgumentException("student not found"));
        return toDto(s);
    }

    @Override
    public StudentInfoDto update(UUID uid, StudentInfoDto dto) {
        StudentInfo existing = repository.findById(uid).orElseThrow(() -> new IllegalArgumentException("student not found"));
        // if StudentID changed, ensure uniqueness
        if (!existing.getStudentID().equals(dto.getStudentID())) {
            repository.findByStudentID(dto.getStudentID()).ifPresent(s -> { throw new IllegalArgumentException("StudentID already exists"); });
        }
        existing.setStudentID(dto.getStudentID());
        existing.setFirstName(dto.getFirstName());
        existing.setLastName(dto.getLastName());
        existing.setDateOfBirth(dto.getDateOfBirth());
        existing.setFatherName(dto.getFatherName());
        existing.setMobileNumber(dto.getMobileNumber());
        // if user provided a new password, validate and hash it
        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            if (dto.getConfirmPassword() == null || !dto.getPassword().equals(dto.getConfirmPassword())) {
                throw new IllegalArgumentException("password and confirmPassword do not match");
            }
            existing.setPassword(hashPassword(dto.getPassword()));
        }
        // do not persist confirmPassword
        existing.setConfirmPassword(null);
        existing.setFeeDue(dto.getFeeDue());
        existing.setGender(dto.getGender());
        existing.setAadharNumber(dto.getAadharNumber());
        existing.setPlaceholder1(dto.getPlaceholder1());
        existing.setPlaceholder2(dto.getPlaceholder2());
        existing.setPlaceholder3(dto.getPlaceholder3());
        StudentInfo saved = repository.save(existing);
        return toDto(saved);
    }

    @Override
    public List<StudentInfoDto> getAllStudents() {
        return repository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    private StudentInfo toEntity(StudentInfoDto dto) {
        StudentInfo s = new StudentInfo();
        s.setUid(dto.getUid());
        s.setStudentID(dto.getStudentID());
        s.setFirstName(dto.getFirstName());
        s.setLastName(dto.getLastName());
        s.setDateOfBirth(dto.getDateOfBirth());
        s.setFatherName(dto.getFatherName());
        s.setMobileNumber(dto.getMobileNumber());
        // password handled separately (hashing) — don't copy raw password here
        s.setFeeDue(dto.getFeeDue());
        s.setGender(dto.getGender());
        s.setAadharNumber(dto.getAadharNumber());
        s.setPlaceholder1(dto.getPlaceholder1());
        s.setPlaceholder2(dto.getPlaceholder2());
        s.setPlaceholder3(dto.getPlaceholder3());
        return s;
    }

    private StudentInfoDto toDto(StudentInfo s) {
        StudentInfoDto dto = new StudentInfoDto();
        dto.setUid(s.getUid());
        dto.setStudentID(s.getStudentID());
        dto.setFirstName(s.getFirstName());
        dto.setLastName(s.getLastName());
        dto.setDateOfBirth(s.getDateOfBirth());
        dto.setFatherName(s.getFatherName());
        dto.setMobileNumber(s.getMobileNumber());
        // do not expose hashed password in DTO
        dto.setPassword(null);
        dto.setConfirmPassword(null);
        dto.setFeeDue(s.getFeeDue());
        dto.setGender(s.getGender());
        dto.setAadharNumber(s.getAadharNumber());
        dto.setPlaceholder1(s.getPlaceholder1());
        dto.setPlaceholder2(s.getPlaceholder2());
        dto.setPlaceholder3(s.getPlaceholder3());
        return dto;
    }

    // PBKDF2 hashing utilities
    private static String hashPassword(String password) {
        int iterations = 65536;
        int keyLength = 256;
        byte[] salt = new byte[16];
        RANDOM.nextBytes(salt);
        byte[] hash = pbkdf2(password.toCharArray(), salt, iterations, keyLength);
        String saltB64 = Base64.getEncoder().encodeToString(salt);
        String hashB64 = Base64.getEncoder().encodeToString(hash);
        return String.format("pbkdf2$%d$%s$%s", iterations, saltB64, hashB64);
    }

    private static byte[] pbkdf2(char[] password, byte[] salt, int iterations, int keyLength) {
        try {
            PBEKeySpec spec = new PBEKeySpec(password, salt, iterations, keyLength);
            SecretKeyFactory skf = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            return skf.generateSecret(spec).getEncoded();
        } catch (InvalidKeySpecException | java.security.NoSuchAlgorithmException e) {
            throw new RuntimeException("Error while hashing a password", e);
        }
    }
}

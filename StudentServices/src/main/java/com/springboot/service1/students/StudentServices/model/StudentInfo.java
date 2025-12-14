package com.springboot.service1.students.StudentServices.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "studentinfo")
public class StudentInfo {

    @Id
    @Column(name = "UID", nullable = false, updatable = false)
    private UUID uid;

    @Column(name = "StudentID", nullable = false, unique = true, length = 50)
    private String studentID;

    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @Column(name = "father_name", length = 150)
    private String fatherName;

    @Column(name = "mobile_number", length = 20)
    private String mobileNumber;

    @Column(name = "password", nullable = false, length = 255)
    private String password;

    // note: storing confirm_password is not recommended, but included to match schema
    @Column(name = "confirm_password", length = 255)
    private String confirmPassword;

    @Column(name = "fee_due")
    private Boolean feeDue = Boolean.FALSE;

    @Column(name = "gender", length = 20)
    private String gender;

    @Column(name = "aadhar_number", length = 12, unique = true)
    private String aadharNumber;

    @Column(name = "placeholder1", length = 255)
    private String placeholder1;

    @Column(name = "placeholder2", length = 255)
    private String placeholder2;

    @Column(name = "placeholder3", length = 255)
    private String placeholder3;

    public StudentInfo() {
    }

    @PrePersist
    public void prePersist() {
        if (this.uid == null) {
            this.uid = UUID.randomUUID();
        }
    }

    // getters and setters

    public UUID getUid() {
        return uid;
    }

    public void setUid(UUID uid) {
        this.uid = uid;
    }

    public String getStudentID() {
        return studentID;
    }

    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getFatherName() {
        return fatherName;
    }

    public void setFatherName(String fatherName) {
        this.fatherName = fatherName;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    public Boolean getFeeDue() {
        return feeDue;
    }

    public void setFeeDue(Boolean feeDue) {
        this.feeDue = feeDue;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getAadharNumber() {
        return aadharNumber;
    }

    public void setAadharNumber(String aadharNumber) {
        this.aadharNumber = aadharNumber;
    }

    public String getPlaceholder1() {
        return placeholder1;
    }

    public void setPlaceholder1(String placeholder1) {
        this.placeholder1 = placeholder1;
    }

    public String getPlaceholder2() {
        return placeholder2;
    }

    public void setPlaceholder2(String placeholder2) {
        this.placeholder2 = placeholder2;
    }

    public String getPlaceholder3() {
        return placeholder3;
    }

    public void setPlaceholder3(String placeholder3) {
        this.placeholder3 = placeholder3;
    }
}


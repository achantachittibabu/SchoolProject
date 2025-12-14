package com.springboot.service1.students.StudentServices.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.UUID;

public class StudentInfoDto implements Serializable {

    private static final long serialVersionUID = 1L;

    private UUID uid;

    @NotBlank
    @Size(max = 50)
    private String studentID;

    @NotBlank
    @Size(max = 100)
    private String firstName;

    @NotBlank
    @Size(max = 100)
    private String lastName;

    private LocalDate dateOfBirth;

    @Size(max = 150)
    private String fatherName;

    @Size(max = 20)
    private String mobileNumber;

    @NotBlank
    @Size(max = 255)
    private String password;

    @Size(max = 255)
    private String confirmPassword;

    private Boolean feeDue;

    @Size(max = 20)
    private String gender;

    @Size(max = 12)
    private String aadharNumber;

    @Size(max = 255)
    private String placeholder1;

    @Size(max = 255)
    private String placeholder2;

    @Size(max = 255)
    private String placeholder3;

    public StudentInfoDto() {
        // no-arg
    }

    public StudentInfoDto(UUID uid, String studentID, String firstName, String lastName,
                          LocalDate dateOfBirth, String fatherName, String mobileNumber,
                          String password, String confirmPassword, Boolean feeDue,
                          String gender, String aadharNumber,
                          String placeholder1, String placeholder2, String placeholder3) {
        this.uid = uid;
        this.studentID = studentID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.fatherName = fatherName;
        this.mobileNumber = mobileNumber;
        this.password = password;
        this.confirmPassword = confirmPassword;
        this.feeDue = feeDue;
        this.gender = gender;
        this.aadharNumber = aadharNumber;
        this.placeholder1 = placeholder1;
        this.placeholder2 = placeholder2;
        this.placeholder3 = placeholder3;
    }

    // getters and setters

    public UUID getUid() { return uid; }
    public void setUid(UUID uid) { this.uid = uid; }

    public String getStudentID() { return studentID; }
    public void setStudentID(String studentID) { this.studentID = studentID; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public String getFatherName() { return fatherName; }
    public void setFatherName(String fatherName) { this.fatherName = fatherName; }

    public String getMobileNumber() { return mobileNumber; }
    public void setMobileNumber(String mobileNumber) { this.mobileNumber = mobileNumber; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getConfirmPassword() { return confirmPassword; }
    public void setConfirmPassword(String confirmPassword) { this.confirmPassword = confirmPassword; }

    public Boolean getFeeDue() { return feeDue; }
    public void setFeeDue(Boolean feeDue) { this.feeDue = feeDue; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getAadharNumber() { return aadharNumber; }
    public void setAadharNumber(String aadharNumber) { this.aadharNumber = aadharNumber; }

    public String getPlaceholder1() { return placeholder1; }
    public void setPlaceholder1(String placeholder1) { this.placeholder1 = placeholder1; }

    public String getPlaceholder2() { return placeholder2; }
    public void setPlaceholder2(String placeholder2) { this.placeholder2 = placeholder2; }

    public String getPlaceholder3() { return placeholder3; }
    public void setPlaceholder3(String placeholder3) { this.placeholder3 = placeholder3; }

    @Override
    public String toString() {
        return "StudentInfoDto{" +
                "uid=" + uid +
                ", studentID='" + studentID + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", dateOfBirth=" + dateOfBirth +
                ", fatherName='" + fatherName + '\'' +
                ", mobileNumber='" + mobileNumber + '\'' +
                ", feeDue=" + feeDue +
                ", gender='" + gender + '\'' +
                ", aadharNumber='" + aadharNumber + '\'' +
                '}';
    }
}

package com.springboot.service1.students.StudentServices.dto;

import com.springboot.service1.students.StudentServices.model.Student;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class StudentDto {

    private Long id;

    @NotBlank(message = "firstName is required")
    private String firstName;

    @NotBlank(message = "lastName is required")
    private String lastName;

    @Email(message = "must be a valid email")
    @NotBlank(message = "email is required")
    private String email;

    @NotNull(message = "age is required")
    private Integer age;

    public StudentDto() {
    }

    public StudentDto(Long id, String firstName, String lastName, String email, Integer age) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.age = age;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public static StudentDto fromEntity(Student s) {
        if (s == null) return null;
        return new StudentDto(s.getId(), s.getFirstName(), s.getLastName(), s.getEmail(), s.getAge());
    }

    public Student toEntity() {
        Student s = new Student();
        s.setId(this.id);
        s.setFirstName(this.firstName);
        s.setLastName(this.lastName);
        s.setEmail(this.email);
        s.setAge(this.age);
        return s;
    }
}

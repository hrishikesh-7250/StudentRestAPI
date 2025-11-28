package com.Student_Management_Sytem.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "First name cannot be null")
    private String firstName;
    @NotNull(message = "Last name cannot be null")
    private String lastName;
    @Email(message = "Email should be valid")
    @NotNull(message = "Email connot be null")
    @Column(unique = true)
    private String email;
    @NotNull(message = "Date of birth cannot be null")
    private LocalDate dob;
    private String course;
    private String grade;
   private String address;


    public Student() {
    }

    public Student(Long id, String firstName, String lastName, String email, LocalDate dob, String course, String grade, String address) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.dob = dob;
        this.course = course;
        this.grade = grade;
        this.address = address;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public @NotNull(message = "First name cannot be null") String getFirstName() {
        return firstName;
    }

    public void setFirstName(@NotNull(message = "First name cannot be null") String firstName) {
        this.firstName = firstName;
    }

    public @NotNull(message = "Last name cannot be null") String getLastName() {
        return lastName;
    }

    public void setLastName(@NotNull(message = "Last name cannot be null") String lastName) {
        this.lastName = lastName;
    }

    public @Email(message = "Email should be valid") @NotNull(message = "Email connot be null") String getEmail() {
        return email;
    }

    public void setEmail(@Email(message = "Email should be valid") @NotNull(message = "Email connot be null") String email) {
        this.email = email;
    }

    public @NotNull(message = "Date of birth cannot be null") LocalDate getDob() {
        return dob;
    }

    public void setDob(@NotNull(message = "Date of birth cannot be null") LocalDate dob) {
        this.dob = dob;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}

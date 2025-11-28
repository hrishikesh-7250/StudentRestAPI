package com.Student_Management_Sytem.controller;

import com.Student_Management_Sytem.entity.Student;
import com.Student_Management_Sytem.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/students")

public class StudentController {

    @Autowired
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<Student> createStudent(@Valid @RequestBody Student student)
    {
        Student createdStudent=studentService.saveStudent(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdStudent);
    }

    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents()
    {
        List<Student> student=studentService.getAllStudents();
        return ResponseEntity.ok(student);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id)
    {
        Student student=studentService.getStudentById(id);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(student);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id)
    {
        studentService.deleteStudent(id);
        return ResponseEntity.ok("Student deleted Successfully..!!");
    }

    @PutMapping("/{id}")

    public ResponseEntity<Student> updateStudent(@Valid @RequestBody Student student,@PathVariable Long id)
    {
        Student student1=studentService.updateStudent(id,student);
        return ResponseEntity.status(HttpStatus.OK).body(student1);
    }

}

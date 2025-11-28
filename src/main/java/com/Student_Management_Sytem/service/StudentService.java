package com.Student_Management_Sytem.service;

import com.Student_Management_Sytem.Repository.StudentRepository;
import com.Student_Management_Sytem.entity.Student;
import com.Student_Management_Sytem.exception.DuplicateResourceException;
import com.Student_Management_Sytem.exception.InvalidDataException;
import com.Student_Management_Sytem.exception.ResourceNotFoundException;
import org.springframework.cache.annotation.Cacheable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class StudentService {

    public final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    private static final Logger logger= LoggerFactory.getLogger(StudentService.class);

    //Create Student
    public Student saveStudent(Student student) {
        logger.info("Saving Student:{}",student.getFirstName());

        Optional<Student> existing=studentRepository.findAll()
                .stream().filter(s->s.getEmail().equals(student.getEmail()))
                .findFirst();

        if (existing.isPresent())
        {
            throw new DuplicateResourceException("Student with email"+student.getEmail()+ " already exists");
        }

        if (student.getFirstName().length()<2)
        {
            throw new InvalidDataException("First name must have at least 2 character");
        }
        return studentRepository.save(student);

    }

    //Get All Students
    @Cacheable(value = "students")
    public List<Student> getAllStudents()
    {
        logger.info("Fetching all students");
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id)
    {
        logger.info("Fetching student with ID:{}",id);
        return studentRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Student with ID " + id + " not found"));

    }

    public void deleteStudent(Long id)
    {
        logger.info("Deleting student with ID:{}",id);
        Student existing=studentRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Student with ID " + id + " not found"));
        studentRepository.delete(existing);
    }

    public Student updateStudent(Long id, Student student) {

        logger.info("Updating student information with ID:{}",id);
        Student ExistingUpdate=studentRepository.findById(student.getId()).orElseThrow(()->new ResourceNotFoundException("Student ID:"+id+" Not Found"));

        ExistingUpdate.setFirstName(student.getFirstName());
        ExistingUpdate.setAddress(student.getAddress());
        ExistingUpdate.setCourse(student.getCourse());
        ExistingUpdate.setEmail(student.getEmail());
        ExistingUpdate.setDob(student.getDob());
        ExistingUpdate.setGrade(student.getGrade());
        ExistingUpdate.setLastName(student.getLastName());
        return studentRepository.save(ExistingUpdate);
    }
}

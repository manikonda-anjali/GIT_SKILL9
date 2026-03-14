package com.klu.controller;

import org.springframework.web.bind.annotation.*;

import com.klu.dto.Student;
import com.klu.exception.StudentNotFoundException;
import com.klu.exception.InvalidInputException;

@RestController
@RequestMapping("/student")
public class StudentController {

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable int id) {

        if (id <= 0) {
            throw new InvalidInputException("Invalid Student ID");
        }

        if (id != 1) {
            throw new StudentNotFoundException("Student not found with id: " + id);
        }

        return new Student(1, "Anjali", "CSE");
    }
}
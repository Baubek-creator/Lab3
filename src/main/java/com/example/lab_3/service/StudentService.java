package com.example.lab_3.service;

import com.example.lab_3.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class StudentService {
    private final List<Student> students = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong(1);

    public List<Student> getAllStudents() {
        return students;
    }

    public void addStudent(String name, String surname, int examScore) {
        if (examScore > 100) examScore = 100;
        Student student = new Student(counter.getAndIncrement(), name, surname, examScore);
        students.add(student);
    }
}

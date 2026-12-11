package com.campus.studentapi.service;

import com.campus.studentapi.exception.DuplicateStudentException;
import com.campus.studentapi.exception.StudentNotFoundException;
import com.campus.studentapi.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Holds all student data in memory (a HashMap), so no database is needed.
 * Data is lost when the application stops.
 */
@Service
public class StudentService {

    // LinkedHashMap keeps students in the order they were added
    private final Map<Integer, Student> students = new LinkedHashMap<>();

    public synchronized Student addStudent(Student student) {
        if (students.containsKey(student.getId())) {
            throw new DuplicateStudentException(student.getId());
        }
        students.put(student.getId(), student);
        return student;
    }

    public synchronized List<Student> getAllStudents() {
        return new ArrayList<>(students.values());
    }

    public synchronized Student getStudentById(Integer id) {
        Student student = students.get(id);
        if (student == null) {
            throw new StudentNotFoundException(id);
        }
        return student;
    }

    public synchronized Student updateStudent(Integer id, Student updated) {
        Student existing = getStudentById(id);   // throws 404 if missing
        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        existing.setDepartment(updated.getDepartment());
        existing.setSemester(updated.getSemester());
        return existing;
    }

    public synchronized void deleteStudent(Integer id) {
        if (students.remove(id) == null) {
            throw new StudentNotFoundException(id);
        }
    }
}

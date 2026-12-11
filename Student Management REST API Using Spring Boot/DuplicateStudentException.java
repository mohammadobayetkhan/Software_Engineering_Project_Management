package com.campus.studentapi.exception;

public class DuplicateStudentException extends RuntimeException {

    public DuplicateStudentException(Integer id) {
        super("Student already exists with id: " + id);
    }
}

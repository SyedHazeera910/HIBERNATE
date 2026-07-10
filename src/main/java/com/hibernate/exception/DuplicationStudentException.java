package com.hibernate.exception;

public class DuplicationStudentException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    public DuplicationStudentException(String message) {
        super(message);
    }
}

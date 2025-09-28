package com.virtualclassroom.exception;

public class ClassroomNotFoundException extends RuntimeException {
    public ClassroomNotFoundException(String msg) {
        super(msg);
    }
}

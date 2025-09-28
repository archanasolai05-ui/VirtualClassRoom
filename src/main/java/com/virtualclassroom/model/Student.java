package com.virtualclassroom.model;

import java.util.*;

public class Student {
    private final String id;
    // key: className + ":" + assignmentTitle → indicates submission
    private final Set<String> submittedKeys = new HashSet<>();

    public Student(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void submit(String className, String assignmentTitle) {
        String key = className + ":" + assignmentTitle;
        submittedKeys.add(key);
    }

    public boolean hasSubmitted(String className, String assignmentTitle) {
        String key = className + ":" + assignmentTitle;
        return submittedKeys.contains(key);
    }
}

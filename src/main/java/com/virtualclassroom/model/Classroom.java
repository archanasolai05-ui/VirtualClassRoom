package com.virtualclassroom.model;

import java.util.*;

public class Classroom {
    private final String name;
    private final Map<String, Student> students = new HashMap<>();
    private final List<Assignment> assignments = new ArrayList<>();

    public Classroom(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addStudent(Student student) {
        students.put(student.getId(), student);
    }

    public Student getStudent(String studentId) {
        return students.get(studentId);
    }

    public void removeStudent(String studentId) {
        students.remove(studentId);
    }

    public Collection<Student> getStudents() {
        return Collections.unmodifiableCollection(students.values());
    }

    public void addAssignment(Assignment a) {
        assignments.add(a);
    }

    public Assignment getAssignmentByTitle(String title) {
        for (Assignment a : assignments) {
            if (a.getTitle().equals(title)) {
                return a;
            }
        }
        return null;
    }

    public List<Assignment> getAssignments() {
        return Collections.unmodifiableList(assignments);
    }

    public boolean hasStudent(String studentId) {
        return students.containsKey(studentId);
    }
}

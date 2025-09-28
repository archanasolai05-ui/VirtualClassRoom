package com.virtualclassroom.manager;

import com.virtualclassroom.exception.*;
import com.virtualclassroom.model.*;
import com.virtualclassroom.util.Logger;

import java.util.*;

public class VirtualClassroomManager {
    private static VirtualClassroomManager instance;
    private final Map<String, Classroom> classrooms = new HashMap<>();

    private VirtualClassroomManager() {}

    public static VirtualClassroomManager getInstance() {
        if (instance == null) {
            instance = new VirtualClassroomManager();
        }
        return instance;
    }

    public void addClassroom(String name) {
        if (classrooms.containsKey(name)) {
            throw new DuplicateEntityException("Classroom already exists: " + name);
        }
        classrooms.put(name, new Classroom(name));
        Logger.log("Classroom [" + name + "] has been created.");
    }

    public void removeClassroom(String name) {
        if (!classrooms.containsKey(name)) {
            throw new ClassroomNotFoundException("Classroom not found: " + name);
        }
        classrooms.remove(name);
        Logger.log("Classroom [" + name + "] has been removed.");
    }

    public void addStudent(String studentId, String className) {
        Classroom cls = classrooms.get(className);
        if (cls == null) {
            throw new ClassroomNotFoundException("Classroom not found: " + className);
        }
        if (cls.hasStudent(studentId)) {
            throw new DuplicateEntityException("Student " + studentId + " already in class " + className);
        }
        Student st = new Student(studentId);
        cls.addStudent(st);
        Logger.log("Student [" + studentId + "] has been enrolled in [" + className + "].");
    }

    public void scheduleAssignment(String className, String title, String description) {
        Classroom cls = classrooms.get(className);
        if (cls == null) {
            throw new ClassroomNotFoundException("Classroom not found: " + className);
        }
        Assignment a = new Assignment(title, description);
        cls.addAssignment(a);
        Logger.log("Assignment for [" + className + "] titled [" + title + "] has been scheduled.");
    }

    public void submitAssignment(String studentId, String className, String assignmentTitle) {
        Classroom cls = classrooms.get(className);
        if (cls == null) {
            throw new ClassroomNotFoundException("Classroom not found: " + className);
        }
        if (!cls.hasStudent(studentId)) {
            throw new StudentNotFoundException("Student " + studentId + " is not in class " + className);
        }

        Student st = cls.getStudent(studentId);
        Assignment a = cls.getAssignmentByTitle(assignmentTitle);
        if (a == null) {
            throw new IllegalArgumentException("Assignment " + assignmentTitle + " does not exist in " + className);
        }

        if (st.hasSubmitted(className, assignmentTitle)) {
            Logger.log("Student [" + studentId + "] has already submitted [" + assignmentTitle + "] for [" + className + "].");
        } else {
            st.submit(className, assignmentTitle);
            Logger.log("Assignment submitted by Student [" + studentId + "] in [" + className + "].");
        }
    }

    public void listClassrooms() {
        if (classrooms.isEmpty()) {
            Logger.log("No classrooms exist.");
            return;
        }
        Logger.log("Existing Classrooms:");
        for (String cname : classrooms.keySet()) {
            Logger.log("- " + cname);
        }
    }

    public void listStudents(String className) {
        Classroom cls = classrooms.get(className);
        if (cls == null) {
            throw new ClassroomNotFoundException("Classroom not found: " + className);
        }
        Collection<Student> students = cls.getStudents();
        if (students.isEmpty()) {
            Logger.log("No students enrolled in [" + className + "].");
        } else {
            Logger.log("Students in [" + className + "]:");
            for (Student s : students) {
                Logger.log("- " + s.getId());
            }
        }
    }
}

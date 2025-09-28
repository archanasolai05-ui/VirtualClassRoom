package com.virtualclassroom.command;

import com.virtualclassroom.manager.VirtualClassroomManager;
import com.virtualclassroom.exception.*;

public class AddStudentCommand implements ICommand {
    @Override
    public void execute(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: add_student <StudentID> <ClassName>");
            return;
        }
        String studentId = args[0];
        String className = args[1];
        try {
            VirtualClassroomManager.getInstance().addStudent(studentId, className);
        } catch (ClassroomNotFoundException | DuplicateEntityException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

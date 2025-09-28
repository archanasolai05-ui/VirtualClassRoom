package com.virtualclassroom.command;

import com.virtualclassroom.manager.VirtualClassroomManager;
import com.virtualclassroom.exception.*;

public class SubmitAssignmentCommand implements ICommand {
    @Override
    public void execute(String[] args) {
        if (args.length < 3) {
            System.out.println("Usage: submit_assignment <StudentID> <ClassName> <AssignmentTitle>");
            return;
        }
        String studentId = args[0];
        String className = args[1];
        String title = args[2];
        try {
            VirtualClassroomManager.getInstance().submitAssignment(studentId, className, title);
        } catch (ClassroomNotFoundException | StudentNotFoundException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

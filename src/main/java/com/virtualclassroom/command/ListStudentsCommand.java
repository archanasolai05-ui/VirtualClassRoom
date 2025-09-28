package com.virtualclassroom.command;

import com.virtualclassroom.manager.VirtualClassroomManager;
import com.virtualclassroom.exception.ClassroomNotFoundException;

public class ListStudentsCommand implements ICommand {
    @Override
    public void execute(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage: list_students <ClassName>");
            return;
        }
        try {
            VirtualClassroomManager.getInstance().listStudents(args[0]);
        } catch (ClassroomNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

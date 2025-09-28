package com.virtualclassroom.command;

import com.virtualclassroom.manager.VirtualClassroomManager;
import com.virtualclassroom.exception.DuplicateEntityException;

public class AddClassroomCommand implements ICommand {
    @Override
    public void execute(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage: add_classroom <ClassName>");
            return;
        }
        String className = args[0];
        try {
            VirtualClassroomManager.getInstance().addClassroom(className);
        } catch (DuplicateEntityException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

package com.virtualclassroom.command;

import com.virtualclassroom.manager.VirtualClassroomManager;
import com.virtualclassroom.exception.ClassroomNotFoundException;

public class ScheduleAssignmentCommand implements ICommand {
    @Override
    public void execute(String[] args) {
        if (args.length < 3) {
            System.out.println("Usage: schedule_assignment <ClassName> <Title> <Description>");
            return;
        }
        String className = args[0];
        String title = args[1];
        String description = args[2];
        try {
            VirtualClassroomManager.getInstance().scheduleAssignment(className, title, description);
        } catch (ClassroomNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

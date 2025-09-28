package com.virtualclassroom.service;

import com.virtualclassroom.command.*;
import com.virtualclassroom.exception.InvalidCommandException;

import java.util.*;

public class CommandProcessor {
    private final Map<String, ICommand> commandMap = new HashMap<>();

    public CommandProcessor() {
        commandMap.put("add_classroom", new AddClassroomCommand());
        commandMap.put("remove_classroom", new ICommand() {
            @Override
            public void execute(String[] args) {
                // Inline simple removal
                if (args.length < 1) {
                    System.out.println("Usage: remove_classroom <ClassName>");
                    return;
                }
                String cls = args[0];
                try {
                    com.virtualclassroom.manager.VirtualClassroomManager.getInstance()
                        .removeClassroom(cls);
                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        });
        commandMap.put("add_student", new AddStudentCommand());
        commandMap.put("schedule_assignment", new ScheduleAssignmentCommand());
        commandMap.put("submit_assignment", new SubmitAssignmentCommand());
        commandMap.put("list_classrooms", new ListClassroomsCommand());
        commandMap.put("list_students", new ListStudentsCommand());
        commandMap.put("exit", new ExitCommand());
    }

    public void process(String inputLine) {
        inputLine = inputLine.trim();
        if (inputLine.isEmpty()) {
            return;
        }
        String[] parts = inputLine.split("\\s+", 2);
        String cmdKey = parts[0];
        String argPart = parts.length > 1 ? parts[1] : "";
        ICommand cmd = commandMap.get(cmdKey.toLowerCase());
        if (cmd == null) {
            System.out.println("Unknown command: " + cmdKey);
            return;
        }
        String[] args = argPart.isEmpty() ? new String[0] : argPart.split("\\s+");
        try {
            cmd.execute(args);
        } catch (InvalidCommandException e) {
            System.out.println("Invalid command usage: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error executing command: " + e.getMessage());
        }
    }
}

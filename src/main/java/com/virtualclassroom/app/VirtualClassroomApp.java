package com.virtualclassroom.app;

import com.virtualclassroom.service.CommandProcessor;

import java.util.Scanner;

public class VirtualClassroomApp {
    public static void main(String[] args) {
        System.out.println("=== Virtual Classroom Manager ===");
        System.out.println("Supported commands:");
        System.out.println("add_classroom <ClassName>");
        System.out.println("remove_classroom <ClassName>");
        System.out.println("add_student <StudentID> <ClassName>");
        System.out.println("schedule_assignment <ClassName> <Title> <Description>");
        System.out.println("submit_assignment <StudentID> <ClassName> <Title>");
        System.out.println("list_classrooms");
        System.out.println("list_students <ClassName>");
        System.out.println("exit");

        Scanner sc = new Scanner(System.in);
        CommandProcessor processor = new CommandProcessor();

        while (true) {
            System.out.print("> ");
            String line = sc.nextLine();
            processor.process(line);
        }
    }
}

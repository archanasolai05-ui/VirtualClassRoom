package com.virtualclassroom.command;

public class ExitCommand implements ICommand {
    @Override
    public void execute(String[] args) {
        System.out.println("Exiting application...");
        System.exit(0);
    }
}

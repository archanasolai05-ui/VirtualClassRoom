package com.virtualclassroom.command;

import com.virtualclassroom.manager.VirtualClassroomManager;

public class ListClassroomsCommand implements ICommand {
    @Override
    public void execute(String[] args) {
        VirtualClassroomManager.getInstance().listClassrooms();
    }
}

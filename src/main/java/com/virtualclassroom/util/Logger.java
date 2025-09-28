package com.virtualclassroom.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger {
    private static final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static void log(String msg) {
        String ts = LocalDateTime.now().format(fmt);
        System.out.println(ts + " | " + msg);
    }
}

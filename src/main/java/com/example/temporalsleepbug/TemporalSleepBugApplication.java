package com.example.temporalsleepbug;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TemporalSleepBugApplication {

    public static final String TASK_QUEUE = "tasks";

    public static void main(String[] args) {
        SpringApplication.run(TemporalSleepBugApplication.class, args);
    }

}

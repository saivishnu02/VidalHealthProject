package com.vidalheath;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HiringTaskApplication implements CommandLineRunner {

    private final HiringService hiringService;

    public HiringTaskApplication(HiringService hiringService) {
        this.hiringService = hiringService;
    }

    public static void main(String[] args) {
        SpringApplication.run(HiringTaskApplication.class, args);
    }

    // This method runs automatically on startup
    @Override
    public void run(String... args) {
        hiringService.startTask();
    }
}

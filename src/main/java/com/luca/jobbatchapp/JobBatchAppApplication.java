package com.luca.jobbatchapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JobBatchAppApplication {

    public static void main(String[] args) {
        System.exit(SpringApplication.exit(SpringApplication.run(JobBatchAppApplication.class, args)));
    }

}

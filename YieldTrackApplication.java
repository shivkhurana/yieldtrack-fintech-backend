package com.yieldtrack;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class YieldTrackApplication {
    public static void main(String[] args) {
        SpringApplication.run(YieldTrackApplication.class, args);
        System.out.println("🚀 YieldTrack Fintech Backend Started on Port 8080");
    }
}
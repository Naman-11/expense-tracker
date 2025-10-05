package com.example.expensetracker;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ExpenseTrackerApplication implements CommandLineRunner {

    @Value("${APP_JWTSECRET:NOT_FOUND}")
    private String jwtSecret;

    @Value("${SPRING_DATASOURCE_USERNAME:NOT_FOUND}")
    private String dbUser;

    public static void main(String[] args) {
        SpringApplication.run(ExpenseTrackerApplication.class, args);
    }

    @Override
    public void run(String... args) {
        System.out.println("🔍 JWT Secret starts with: " +
                (jwtSecret.length() > 5 ? jwtSecret.substring(0, 5) + "..." : jwtSecret));
        System.out.println("🔍 DB Username: " + dbUser);
    }
}

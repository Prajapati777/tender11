package com.tender;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * Main Spring Boot Application for Tender Management System
 */
@SpringBootApplication
@EnableTransactionManagement
@EnableScheduling
@ComponentScan(basePackages = "com.tender")
public class TenderManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(TenderManagementApplication.class, args);
    }
}

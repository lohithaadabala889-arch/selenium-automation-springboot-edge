package com.example.seleniumautomation;

import com.example.seleniumautomation.service.AutomationService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SeleniumAutomationApplication implements CommandLineRunner {

    private final AutomationService automationService;

    public SeleniumAutomationApplication(AutomationService automationService) {
        this.automationService = automationService;
    }

    public static void main(String[] args) {
        SpringApplication.run(SeleniumAutomationApplication.class, args);
    }

    @Override
    public void run(String... args) {
        automationService.runAutomation();
    }
}

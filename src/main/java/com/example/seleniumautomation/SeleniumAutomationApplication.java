package com.example.seleniumautomation;

import com.example.seleniumautomation.service.LoginAutomationService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SeleniumAutomationApplication implements CommandLineRunner {

    private final ApplicationContext context;

    public SeleniumAutomationApplication(ApplicationContext context) {
        this.context = context;
    }

    public static void main(String[] args) {
        SpringApplication.run(SeleniumAutomationApplication.class, args);
    }

    @Override
    public void run(String... args) {
        // Choose which automation to run
        LoginAutomationService loginAutomation = context.getBean(LoginAutomationService.class);
        loginAutomation.runLoginAutomation();
    }
}

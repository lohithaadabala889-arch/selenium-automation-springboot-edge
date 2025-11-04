package com.example.seleniumautomation.service;

import org.openqa.selenium.WebDriver;
import org.springframework.stereotype.Service;

@Service
public class AutomationService {

    private final WebDriver webDriver;

    public AutomationService(WebDriver webDriver) {
        this.webDriver = webDriver;
    }

    public void runAutomation() {
        webDriver.get("https://www.google.com");
        System.out.println("Opened Google successfully!");
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        webDriver.quit();
    }
}

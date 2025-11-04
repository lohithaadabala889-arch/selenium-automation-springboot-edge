package com.example.seleniumautomation.service;

import com.example.seleniumautomation.model.LoginPage;
import org.openqa.selenium.WebDriver;
import org.springframework.stereotype.Service;

@Service
public class LoginAutomationService {

    private final WebDriver driver;

    public LoginAutomationService(WebDriver driver) {
        this.driver = driver;
    }

    public void runLoginAutomation() {
        try {
            LoginPage loginPage = new LoginPage(driver);

            loginPage.login("standard_user", "secret_sauce");

            if (loginPage.isLoginSuccessful()) {
                System.out.println("✅ Login successful!");
            } else {
                System.out.println("❌ Login failed.");
            }

            // ✅ Keep the browser open for 5 seconds before closing
            Thread.sleep(5000);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Ensure browser closes cleanly after the delay
            driver.quit();
            System.out.println("🔒 Browser closed.");
        }
    }
}

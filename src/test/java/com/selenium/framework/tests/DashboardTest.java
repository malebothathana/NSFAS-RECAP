/*
package com.selenium.framework.tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DashboardTest {

    private WebDriver driver;
    private WebDriverWait wait;

    private final String baseUrl = "https://nsfas-uat.fingasnap.co.za/";
    private final String email = "canopo4360@fararo1.com";  // Your login email
    private final String password = "P@ss1234";              // Your login password

    @BeforeEach
    public void setUp() {
        // Set the path to your chromedriver executable if needed
        // System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(60));
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void loginNavigateAndAddProperty() {
        // 1. Navigate to the website
        driver.get(baseUrl);

        // 2. Log in
        WebElement signInBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("button[data-testid='signin-signin-btn-p']")));
        signInBtn.click();

        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input[data-testid='ap-signin-email-input']")));
        emailInput.sendKeys(email);

        WebElement passwordInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input[data-testid='ap-signin-password-input']")));
        passwordInput.sendKeys(password);

        WebElement submitBtn = driver.findElement(
                By.cssSelector("button[data-testid='ap-signin-submit-btn']"));
        submitBtn.click();

        // 3. Wait for "My Residence" section and click it
        WebElement residenceDiv = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("div.p-6.py-4.h-full.flex.flex-col.justify-center.items-center")));
        residenceDiv.click();

        // 4. Wait for the "Add New Property" button and click it
        WebElement addPropertyBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(., 'Add New Property')]")));
        addPropertyBtn.click();

        System.out.println("Successfully navigated to 'Add New Property' from Dashboard.");
    }
}

 */
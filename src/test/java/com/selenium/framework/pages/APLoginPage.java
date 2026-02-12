package com.selenium.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class APLoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Constructor
    public APLoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    // Locators
    private By emailInput = By.cssSelector("input[data-testid='ap-signin-email-input']");
    private By passwordInput = By.cssSelector("input[data-testid='ap-signin-password-input']");
    private By signInButton = By.cssSelector("button[data-testid='ap-signin-submit-btn']");

    // Actions
    public void enterEmail(String email) {
        WebElement emailElem = wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput));
        emailElem.clear();
        emailElem.sendKeys(email);
    }

    public void enterPassword(String password) {
        WebElement passwordElem = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput));
        passwordElem.clear();
        passwordElem.sendKeys(password);
    }

    public void clickSignInButton() {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(signInButton));
        button.click();
    }
}

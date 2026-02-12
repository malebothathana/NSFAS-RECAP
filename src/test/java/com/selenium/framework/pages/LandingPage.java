package com.selenium.framework.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class LandingPage {

    WebDriver driver;
    WebDriverWait wait;

    // Constructor
    public LandingPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(60)); // Long wait for slow-loading JS
    }

    // Click the first Sign In button
    public void clickSignIn() {
        // Wait until button is visible AND enabled
        WebElement signInBtn = wait.until(driver -> {
            WebElement btn = driver.findElement(By.cssSelector("button[data-testid='landing-signin-btn']"));
            return (btn.isDisplayed() && btn.isEnabled()) ? btn : null;
        });

        // Try normal click first, fallback to JS click if blocked
        try {
            signInBtn.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", signInBtn);
        }
    }
}

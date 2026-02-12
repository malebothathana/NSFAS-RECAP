package com.selenium.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DashboardPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public DashboardPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // Wait until dashboard URL is loaded
    public void waitForDashboard() {
        wait.until(ExpectedConditions.urlContains("/dashboard"));
    }

    // Click "My Residence" card
    public void clickMyResidence() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//h3[text()='My Residence']/parent::div")
        )).click();
    }

    // Click "Add New Property" button
    public void clickAddNewProperty() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(text(),'Add New Property')]")
        )).click();
    }
}

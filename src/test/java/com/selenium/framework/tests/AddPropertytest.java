/*
package com.selenium.framework.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AddPropertytest {

    public static void addProperty(WebDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        // Sign In
        driver.findElement(By.cssSelector("button[data-testid='signin-signin-btn-p']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[data-testid='ap-signin-email-input']"))).sendKeys("canopo4360@fararo1.com");
        driver.findElement(By.cssSelector("input[data-testid='ap-signin-password-input']")).sendKeys("P@ss1234");
        driver.findElement(By.cssSelector("button[data-testid='ap-signin-submit-btn']")).click();

        // Wait for Dashboard
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.p-6.py-4.h-full.flex.flex-col.justify-center.items-center")));

        // Click "Add New Property"
        driver.findElement(By.xpath("//button[contains(., 'Add New Property')]")).click();

        // Enter Property Name
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("propertyName"))).sendKeys("nest villa");

        // Select Province
        driver.findElement(By.xpath("//button[@type='button' and contains(., 'Select province')]")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(., 'KwaZulu natal')]"))).click();

        // Select Campus
        driver.findElement(By.xpath("//button[@type='button' and contains(., 'Select a campus')]")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(., 'Your Campus Name')]"))).click();

        // Distance to Campus
        WebElement kmInput = driver.findElement(By.id("KMToCampus"));
        kmInput.clear();
        kmInput.sendKeys("5");

        // Add Address
        driver.findElement(By.xpath("//button[contains(., 'Add Address')]")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Enter your address...']"))).sendKeys("17 Begonia St, Carletonville, South Africa");
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(., '17 Begonia St, Carletonville, South Africa')]"))).click();

        // Apply Address
        WebElement applyBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(., 'Apply')]")));
        applyBtn.click();

        // Property Features
        driver.findElement(By.xpath("//span[contains(., 'Unisex')]/parent::label")).click();
        driver.findElement(By.xpath("//button[contains(., 'Select room type')]")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(., 'Single Room (1 Bed)')]"))).click();
        WebElement quantity = driver.findElement(By.id("Quantity"));
        quantity.clear();
        quantity.sendKeys("2");
        WebElement totalBeds = driver.findElement(By.id("totalBeds"));
        totalBeds.clear();
        totalBeds.sendKeys("4");
        driver.findElement(By.xpath("//button[contains(., 'Select accessibility option')]")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(., 'Self-catered')]"))).click();

        // Next steps
        driver.findElement(By.xpath("//button[contains(., 'Next')]")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(., 'Next')]"))).click();

        // Rooms
        driver.findElement(By.xpath("//button[contains(., '2')]")).click(); // Laundry rooms
        driver.findElement(By.xpath("//button[contains(., '2')]")).click(); // Study rooms

        // Next
        driver.findElement(By.xpath("//button[contains(., 'Next')]")).click();

        // Additional Options
        driver.findElement(By.xpath("//button[contains(., 'Yes')]")).click(); // Backup generator
        driver.findElement(By.xpath("//button[contains(., 'No')]")).click(); // Biometrics
        driver.findElement(By.xpath("//button[contains(., 'Yes')]")).click(); // IT room
        driver.findElement(By.xpath("//button[contains(., 'Yes')]")).click(); // Utility room
        driver.findElement(By.xpath("//button[contains(., 'Yes')]")).click(); // WiFi

        // Next
        driver.findElement(By.xpath("//button[contains(., 'Next')]")).click();

        //upload property images
        // Wait until the upload icon is clickable and click it to activate the file input
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("svg.lucide-upload"))).click();

// Locate the file input element (it's often hidden, but accessible via DOM)
        WebElement uploadInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@type='file']")));

// Upload first image
        uploadInput.sendKeys("\"C:\\Users\\JacobRiba\\Downloads\\pexels-artbovich-8142977.jpg\"");
        Thread.sleep(1000); // Optional: wait for upload to process

// Upload second image
        uploadInput.sendKeys("\"C:\\Users\\JacobRiba\\Downloads\\pexels-artbovich-8142977.jpg\"");
        Thread.sleep(1000);

// Upload third image
        uploadInput.sendKeys("\"C:\\Users\\JacobRiba\\Downloads\\pexels-artbovich-8142977.jpg\"");
        Thread.sleep(1000);

// Upload fourth image
        uploadInput.sendKeys("\"C:\\Users\\JacobRiba\\Downloads\\pexels-artbovich-8142977.jpg\"");
        Thread.sleep(1000);

        // Upload Document
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("svg.lucide-upload"))).click();
        WebElement uploadInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@type='file']")));
        uploadInput.sendKeys("\"C:\\Users\\JacobRiba\\Downloads\\pexels-artbovich-8142977.jpg\""); // Change path accordingly

        // Upload Document
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("svg.lucide-upload"))).click();
        WebElement uploadInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@type='file']")));
        uploadInput.sendKeys("\"C:\\Users\\JacobRiba\\Downloads\\pexels-artbovich-8142977.jpg\""); // Change path accordingly

        // Upload Document
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("svg.lucide-upload"))).click();
        WebElement uploadInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@type='file']")));
        uploadInput.sendKeys("\"C:\\Users\\JacobRiba\\Downloads\\pexels-artbovich-8142977.jpg\""); // Change path accordingly

        // Upload Document
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("svg.lucide-upload"))).click();
        WebElement uploadInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@type='file']")));
        uploadInput.sendKeys("\"C:\\Users\\JacobRiba\\Downloads\\pexels-artbovich-8142977.jpg\""); // Change path accordingly

        // Next
        driver.findElement(By.xpath("//button[contains(., 'Next')]")).click();

        // Payment
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(), 'Pay Now')]"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[.//span[contains(text(), 'Pay Online')]]"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(@class, 'wf-button') and contains(text(), 'Complete Payment')]"))).click();

        // Wait for redirect message
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(), 'Redirecting to homepage')]")));

        // Confirm redirect to homepage
        driver.findElement(By.xpath("//span[contains(text(), 'Redirecting to homepage')]")).click();

        System.out.println("Property added successfully!");
    }
}*/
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

public class AddPropertytest {

    public static void addProperty(WebDriver driver) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        // Sign In
        driver.findElement(By.cssSelector("button[data-testid='signin-signin-btn-p']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[data-testid='ap-signin-email-input']"))).sendKeys("canopo4360@fararo1.com");
        driver.findElement(By.cssSelector("input[data-testid='ap-signin-password-input']")).sendKeys("P@ss1234");
        driver.findElement(By.cssSelector("button[data-testid='ap-signin-submit-btn']")).click();

        // Wait for Dashboard
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.p-6.py-4.h-full.flex.flex-col.justify-center.items-center")));

        // Click "Add New Property"
        driver.findElement(By.xpath("//button[contains(., 'Add New Property')]")).click();

        // Enter Property Name
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("propertyName"))).sendKeys("nest villa");

        // Select Province
        driver.findElement(By.xpath("//button[@type='button' and contains(., 'Select province')]")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(., 'KwaZulu natal')]"))).click();

        // Select Campus
        driver.findElement(By.xpath("//button[@type='button' and contains(., 'Select a campus')]")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(., 'Your Campus Name')]"))).click();

        // Distance to Campus
        WebElement kmInput = driver.findElement(By.id("KMToCampus"));
        kmInput.clear();
        kmInput.sendKeys("5");

        // Add Address
        driver.findElement(By.xpath("//button[contains(., 'Add Address')]")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Enter your address...']"))).sendKeys("17 Begonia St, Carletonville, South Africa");
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(., '17 Begonia St, Carletonville, South Africa')]"))).click();

        // Apply Address
        WebElement applyBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(., 'Apply')]")));
        applyBtn.click();

        // Property Features
        driver.findElement(By.xpath("//span[contains(., 'Unisex')]/parent::label")).click();
        driver.findElement(By.xpath("//button[contains(., 'Select room type')]")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(., 'Single Room (1 Bed)')]"))).click();
        WebElement quantity = driver.findElement(By.id("Quantity"));
        quantity.clear();
        quantity.sendKeys("2");
        WebElement totalBeds = driver.findElement(By.id("totalBeds"));
        totalBeds.clear();
        totalBeds.sendKeys("4");
        driver.findElement(By.xpath("//button[contains(., 'Select accessibility option')]")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(., 'Self-catered')]"))).click();

        // Next steps
        driver.findElement(By.xpath("//button[contains(., 'Next')]")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(., 'Next')]"))).click();

        // Rooms
        driver.findElement(By.xpath("//button[contains(., '2')]")).click(); // Laundry rooms
        driver.findElement(By.xpath("//button[contains(., '2')]")).click(); // Study rooms

        // Next
        driver.findElement(By.xpath("//button[contains(., 'Next')]")).click();

        // Additional Options
        driver.findElement(By.xpath("//button[contains(., 'Yes')]")).click(); // Backup generator
        driver.findElement(By.xpath("//button[contains(., 'No')]")).click(); // Biometrics
        driver.findElement(By.xpath("//button[contains(., 'Yes')]")).click(); // IT room
        driver.findElement(By.xpath("//button[contains(., 'Yes')]")).click(); // Utility room
        driver.findElement(By.xpath("//button[contains(., 'Yes')]")).click(); // WiFi

        // Next
        driver.findElement(By.xpath("//button[contains(., 'Next')]")).click();

        // Upload property images
        // Wait until the upload icon is clickable and click it to open the file input
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("svg.lucide-upload"))).click();

        // Locate the file input once
        WebElement uploadInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@type='file']")));

        // Upload 4 images sequentially
        String imagePath = "C:\\Users\\JacobRiba\\Downloads\\pexels-artbovich-8142977.jpg"; // Change to your image path
        uploadInput.sendKeys(imagePath);
        Thread.sleep(1000);
        uploadInput.sendKeys(imagePath);
        Thread.sleep(1000);
        uploadInput.sendKeys(imagePath);
        Thread.sleep(1000);
        uploadInput.sendKeys(imagePath);
        Thread.sleep(1000);

        // Proceed to upload document (if needed)
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("svg.lucide-upload"))).click();
        WebElement docUploadInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@type='file']")));
        String docPath = "C:\\Users\\JacobRiba\\Downloads\\pexels-artbovich-8142977.jpg"; // Change to your actual document path
        docUploadInput.sendKeys(docPath);

        // Next
        driver.findElement(By.xpath("//button[contains(., 'Next')]")).click();

        // Payment process
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(), 'Pay Now')]"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[.//span[contains(text(), 'Pay Online')]]"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(@class, 'wf-button') and contains(text(), 'Complete Payment')]"))).click();

        // Wait for redirect message
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(), 'Redirecting to homepage')]")));

        // Confirm redirect
        driver.findElement(By.xpath("//span[contains(text(), 'Redirecting to homepage')]")).click();

        System.out.println("Property added successfully!");
    }
}
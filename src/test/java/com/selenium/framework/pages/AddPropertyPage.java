import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AddPropertyPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public AddPropertyPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Locators
    private By signInButton = By.cssSelector("button[data-testid='signin-signin-btn-p']");
    private By emailInput = By.cssSelector("input[data-testid='ap-signin-email-input']");
    private By passwordInput = By.cssSelector("input[data-testid='ap-signin-password-input']");
    private By submitButton = By.cssSelector("button[data-testid='ap-signin-submit-btn']");
    private By myResidenceSection = By.cssSelector("div.p-6.py-4.h-full.flex.flex-col.justify-center.items-center");
    private By addNewPropertyButton = By.xpath("//button[contains(., 'Add New Property')]");
    private By propertyNameInput = By.id("propertyName");
    private By selectProvinceButton = By.xpath("//button[@type='button' and contains(., 'Select province')]");
    private By kwaZuluNatalOption = By.xpath("//span[contains(., 'KwaZulu natal')]");
    private By selectCampusButton = By.xpath("//button[@type='button' and contains(., 'Select a campus')]");
    private By kmToCampusInput = By.id("KMToCampus");
    private By addAddressButton = By.xpath("//button[contains(., 'Add Address')]");
    private By addressInput = By.xpath("//input[@placeholder='Enter your address...']");
    private By addressSelector = By.xpath("//div[contains(., '17 Begonia St, Carletonville, South Africa')]");
    private By applyButton = By.xpath("//button[contains(., 'Apply')]");
    private By unisexButton = By.xpath("//span[contains(., 'Unisex')]/parent::label");
    private By selectRoomTypeButton = By.xpath("//button[contains(., 'Select room type')]");
    private By singleRoomOption = By.xpath("//button[contains(., 'Single Room (1 Bed)')]");
    private By quantityInput = By.id("Quantity");
    private By totalBedsInput = By.id("totalBeds");
    private By accessibilityButton = By.xpath("//button[contains(., 'Select accessibility option')]");
    private By selfCateredButton = By.xpath("//button[contains(., 'Self-catered')]");
    private By nextButton = By.xpath("//button[contains(., 'Next')]");
    private By laundryRoomsButton = By.xpath("//button[contains(., '2')]");
    private By studyRoomsButton = By.xpath("//button[contains(., '2')]");
    private By backupGeneratorYes = By.xpath("//button[contains(., 'Yes')]");
    private By biometricsNo = By.xpath("//button[contains(., 'No')]");
    private By itRoomYes = By.xpath("//button[contains(., 'Yes')]");
    private By utilityRoomYes = By.xpath("//button[contains(., 'Yes')]");
    private By wifiYes = By.xpath("//button[contains(., 'Yes')]");
    private By uploadSvg = By.cssSelector("svg.lucide-upload");
    private By fileInput = By.xpath("//input[@type='file']");

    // Methods to interact

    public void clickSignIn() {
        driver.findElement(signInButton).click();
    }

    public void login(String email, String password) {
        driver.findElement(emailInput).sendKeys(email);
        driver.findElement(passwordInput).sendKeys(password);
        driver.findElement(submitButton).click();
    }

    public boolean waitForDashboard() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(myResidenceSection));
        return true;
    }

    public void clickAddNewProperty() {
        driver.findElement(addNewPropertyButton).click();
    }

    public void enterPropertyName(String name) {
        driver.findElement(propertyNameInput).sendKeys(name);
    }

    public void selectProvince() {
        driver.findElement(selectProvinceButton).click();
        wait.until(ExpectedConditions.elementToBeClickable(kwaZuluNatalOption)).click();
    }

    public void selectCampus() {
        driver.findElement(selectCampusButton).click();
        // Add wait and select campus option here
        // Example:
        // wait.until(ExpectedConditions.elementToBeClickable(campusOption)).click();
    }

    public void setDistanceToCampus(String km) {
        WebElement kmInput = driver.findElement(kmToCampusInput);
        kmInput.clear();
        kmInput.sendKeys(km);
    }

    public void addAddress(String address) {
        driver.findElement(addAddressButton).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(addressInput)).sendKeys(address);
        wait.until(ExpectedConditions.elementToBeClickable(addressSelector)).click();
        wait.until(ExpectedConditions.elementToBeClickable(applyButton)).click();
    }

    public void selectRoomType() {
        driver.findElement(selectRoomTypeButton).click();
        wait.until(ExpectedConditions.elementToBeClickable(singleRoomOption)).click();
    }

    public void setNumberOfRooms(int quantity, int beds) {
        WebElement qty = driver.findElement(quantityInput);
        WebElement bedsInput = driver.findElement(totalBedsInput);
        qty.clear();
        qty.sendKeys(String.valueOf(quantity));
        bedsInput.clear();
        bedsInput.sendKeys(String.valueOf(beds));
    }

    public void selectAccessibility() {
        driver.findElement(accessibilityButton).click();
        // Add options as needed
    }

    public void selectSelfCatered() {
        driver.findElement(selfCateredButton).click();
    }

    public void clickNext() {
        driver.findElement(nextButton).click();
    }

    public void setRoomsAndFacilities() {
        driver.findElement(laundryRoomsButton).click();
        driver.findElement(studyRoomsButton).click();
        driver.findElement(backupGeneratorYes).click();
        driver.findElement(biometricsNo).click();
        driver.findElement(itRoomYes).click();
        driver.findElement(utilityRoomYes).click();
        driver.findElement(wifiYes).click();
    }

    public void uploadDocuments(String[] filePaths) {
        driver.findElement(uploadSvg).click();
        WebElement fileInputElement = wait.until(ExpectedConditions.presenceOfElementLocated(fileInput));
        for (String path : filePaths) {
            fileInputElement.sendKeys(path);
            // Optional: wait for upload to complete or add delay
        }
    }

    public void finalize() {
        wait.until(ExpectedConditions.elementToBeClickable(nextButton)).click();
    }

    // Additional methods as needed

}
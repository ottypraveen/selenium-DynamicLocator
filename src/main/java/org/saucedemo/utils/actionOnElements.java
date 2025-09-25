package org.saucedemo.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.saucedemo.factory.DriverFactory;

import java.time.Duration;

public class actionOnElements implements ActionInterface{

    private WebDriver driver;

    // Constructor requires initialized WebDriver
    public actionOnElements(WebDriver driver) {
        if (driver == null) {
            throw new IllegalStateException("WebDriver is not initialized");
        }
        this.driver = driver;
    }

    // Click on element safely
    @Override
    public void click(WebElement element) {
        waitForElementVisible(element, 5);
        element.click();
    }

    // Set implicit wait for driver
    @Override
    public void setImplicitWait(int seconds) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
    }

    // Explicit wait until element is visible
    @Override
    public void waitForElementVisible(WebElement element, int timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    // Enter text into input fields safely
    @Override
    public void enterText(WebElement element, String input) {
        waitForElementVisible(element, 5);

        String tagName = element.getTagName();
        if (!tagName.equalsIgnoreCase("input") && !tagName.equalsIgnoreCase("textarea")) {
            throw new IllegalStateException("Cannot enter text into non-input element: " + tagName);
        }


        element.sendKeys(input);  // Enter new text
    }
}

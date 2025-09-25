package org.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.saucedemo.factory.DriverFactory;
import org.saucedemo.utils.actionOnElements;

import java.util.Map;

public class LoginlocatorGenerator {


    private WebDriver driver;
    private actionOnElements act;

    private String usernameXPath;
    private String passwordXPath;
    private String loginButtonXPath;

    // Constructor accepts initialized WebDriver
    public LoginlocatorGenerator(WebDriver driver) {
        if (driver == null) {
            throw new IllegalStateException("WebDriver is not initialized");
        }
        this.driver =driver;
        this.act = new actionOnElements(this.driver);

        // Generate locators dynamically
        String pageSource = driver.getPageSource();
        Map<String, String> locators = FullDynamicLocatorGenerator.generateAllXPaths(pageSource);

        usernameXPath = locators.entrySet().stream()
                .filter(e -> e.getValue().contains("@name='user-name'"))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElse("//input[@name='user-name']");

        passwordXPath = locators.entrySet().stream()
                .filter(e -> e.getValue().contains("@name='password'"))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElse("//input[@name='password']");

        loginButtonXPath = locators.entrySet().stream()
                .filter(e -> e.getValue().contains("@id='login-button'"))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElse("//input[@type='submit']");
    }

    // Generic method to get WebElement by XPath
    public WebElement getElement(String xpath) {
        return driver.findElement(By.xpath(xpath));
    }

    // Perform login
    public void login(String username, String password) {

        WebElement usernameField = getElement(usernameXPath);
        WebElement passwordField = getElement(passwordXPath);
        WebElement loginButton = getElement(loginButtonXPath);

        // Wait until fields are visible (optional but recommended)
        act.waitForElementVisible(usernameField, 10);
        act.waitForElementVisible(passwordField, 10);
        act.waitForElementVisible(loginButton, 10);

        // Enter credentials
        act.enterText(usernameField, username);
        act.enterText(passwordField, password);

        // Click login button
        act.click(loginButton);
    }
}

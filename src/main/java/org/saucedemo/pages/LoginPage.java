package org.saucedemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.saucedemo.factory.DriverFactory;
import org.saucedemo.utils.actionOnElements;

public class LoginPage {



    WebDriver driver;
    actionOnElements act;

    // PageFactory locators
    @FindBy(id = "user-name")
    private WebElement username;

    @FindBy(id = "password")
    private WebElement password;

    @FindBy(id = "login-button")
    private WebElement loginBtn;

    @FindBy(xpath = "//div[contains(text(),'Swag Labs')]")
    private WebElement welCometext;


    // Constructor to initialize elements
    public LoginPage() {
        this.driver = DriverFactory.getDriver();
        PageFactory.initElements(driver, this);
        act = new actionOnElements(driver);
    }


    public void login(String user, String pass) {
        act.waitForElementVisible(username, 10);
        username.clear();
        username.sendKeys(user);
        act.waitForElementVisible(password, 10); // wait before typing
        password.clear();
        password.sendKeys(pass);
        act.click(loginBtn);
        act.waitForElementVisible(welCometext,20);


    }


}

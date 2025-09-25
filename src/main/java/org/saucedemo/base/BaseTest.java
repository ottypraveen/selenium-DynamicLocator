package org.saucedemo.base;

import org.openqa.selenium.WebDriver;
import org.saucedemo.factory.DriverFactory;

public class BaseTest {



    protected WebDriver driver;


    public void setUp(String browser) {
        DriverFactory.getInstance().setDriver(browser);
        driver = DriverFactory.getDriver();
        driver.get("https://www.saucedemo.com/");
    }


    public void tearDown() {
        DriverFactory.quitBrowser();
    }

}

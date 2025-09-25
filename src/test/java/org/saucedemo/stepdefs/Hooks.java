package org.saucedemo.stepdefs;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.WebDriver;
import org.saucedemo.factory.DriverFactory;
import org.saucedemo.utils.Log;

public class Hooks {

    private WebDriver driver;

    @Before
    public void setUp(Scenario scenario) {
        // You can set the browser dynamically here, for now let's use Chrome
        String browser = System.getProperty("browser", "chrome"); // default to Chrome
        DriverFactory.getInstance().setDriver(browser);
        driver = DriverFactory.getDriver();
        driver.get("https://www.saucedemo.com/");

        Log.info("Scenario: " + scenario.getName() + " — Browser initialized: " + browser);


    }

    // This runs after each scenario
    @After
    public void tearDown(Scenario scenario) {
        DriverFactory.quitBrowser();
        Log.info("Scenario: " + scenario.getName() + " — Browser session ended");
    }
}

package org.saucedemo.factory;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.HashMap;
import java.util.Map;

public class DriverFactory {
    private static DriverFactory instance;
    private static ThreadLocal<WebDriver> tldriver = new ThreadLocal<>();

    private DriverFactory() {}

    private void initDriver(String browser) {
        switch (browser.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--remote-allow-origins=*");
                chromeOptions.addArguments("--start-maximized");
                Map<String, Object> prefs=new HashMap<>();
                prefs.put("credentials_enable_service", false);
                prefs.put("profile.password_manager_enabled", false);
                chromeOptions.setExperimentalOption("prefs",prefs);

                // Always overwrite previous driver
                if (tldriver.get() != null) {
                    tldriver.get().quit();
                    tldriver.remove();
                }


                tldriver.set(new ChromeDriver(chromeOptions));
                break;

            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                tldriver.set(new FirefoxDriver());
                break;

            case "edge":
                WebDriverManager.edgedriver().setup();
                tldriver.set(new EdgeDriver());
                break;

            default:
                throw new IllegalArgumentException("Unsupported browser: " + browser);
        }
    }

    // Singleton instance
    public static DriverFactory getInstance() {
        if (instance == null) {
            instance = new DriverFactory();
        }
        return instance;
    }


    public void setDriver(String browser) {
        if (tldriver.get() == null) {
            initDriver(browser);
        }
    }


    public static WebDriver getDriver() {
        return tldriver.get();
    }

    public static void quitBrowser() {
        if (tldriver.get() != null) {
            tldriver.get().quit();
            tldriver.remove();
        }
    }
}

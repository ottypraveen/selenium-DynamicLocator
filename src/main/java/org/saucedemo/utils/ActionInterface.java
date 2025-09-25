package org.saucedemo.utils;

import org.openqa.selenium.WebElement;

public interface ActionInterface {



    void click(WebElement element);

    // Implicit wait (usually set once per driver)
    void setImplicitWait(int seconds);

    // Explicit wait until element is visible
    void waitForElementVisible(WebElement element, int timeoutSeconds);

    void enterText(WebElement element,String input);


}

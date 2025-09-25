package org.saucedemo.stepdefs;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.saucedemo.factory.DriverFactory;
import org.saucedemo.pages.LoginlocatorGenerator;

public class LoginSteps {
    private LoginlocatorGenerator login;

    private LoginlocatorGenerator loginPage;

    @Given("I open the SauceDemo login page in {string}")
    public void i_open_the_sauce_demo_login_page_in(String browser) {

        loginPage = new LoginlocatorGenerator(DriverFactory.getDriver());
    }

    @When("I login with username {string} and password {string}")
    public void i_login_with_username_and_password(String username, String password) {
        // Perform login using the updated LoginlocatorGenerator
        loginPage.login(username, password);
    }
}

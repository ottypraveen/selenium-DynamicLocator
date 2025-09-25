Feature: Purchase products on SauceDemo

  Scenario: Login and purchase products on Chrome

    Given I open the SauceDemo login page in "Chrome"
    When I login with username "standard_user" and password "secret_sauce"

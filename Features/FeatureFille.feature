Feature: Login

  Scenario: Successful Login with Valid Credentials.
    Given User launch Chrome Browser
    When User opens URL "https://www.saucedemo.com/" #https://admin-demo.nopcommerce.com/login
    And User enters Email as "standard_user" and Password as "secret_sauce" #admin@yourstore.com #admin
    And Click on Login
    Then Page Title should be "Swag Labs" #Dashboard / nopCommerce administration
    When User click on Log out link
    Then Page Title should be "Swag Labs"  #Your store. Login
    And Close browser

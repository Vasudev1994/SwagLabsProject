Feature: Login Functionality

Scenario: Verify login with valid credentials
Given  user should access application url as "https://www.saucedemo.com/"
When   user should enter Username as "standard_user" and Password as "secret_sauce"
Then   user should click on login button
And    user should verify the homepage title as "Swag Labs"


Scenario: Verify order has been successfull
Given  user should access application url as "https://www.saucedemo.com/"
When   user should enter Username as "standard_user" and Password as "secret_sauce"
Then   user should click on login button
And    user should verify the homepage title as "Swag Labs"
Then   user should click on Sauce Labs Bike Light item
Then   user should click on add to cart button
Then   user should click on cart option
Then   user should click on checkout button
Then   user should enter firstname as "xyz",lastname as "yza"& zipcode as "9999"
Then   user should click on continue button
Then   user should click on finish button
Then   user should verify the order message as "Thank you for your order!"

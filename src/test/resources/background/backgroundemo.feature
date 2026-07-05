Feature: Background Demo
  Background: user is logged in to sauce demo app
    Given user is on the login page
    When user enters valid username and password
    Then user should be logged in successfully

    Scenario: user is on the products page
      Given user is on the products page
      When user clicks on a product
      Then user should be navigated to the product details page

    Scenario:  user is on the cart page
      Given user is on the cart page
      When user clicks on the checkout button
      Then user should be navigated to the checkout page
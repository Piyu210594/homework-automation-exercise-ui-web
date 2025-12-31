Feature: Subscription Functionality
  As a user
  I want to subscribe from different pages
  So that I can receive updates via email

  Background:
    Given I navigate to the homepage
    And I validate homepage is visible or not

  @smoke
  Scenario: TC_10:Validate subscribe functionality for footer
    When I scroll down to the footer
    Then I should see "SUBSCRIPTION" text
    When I subscribe with email "test_unique_123@example.com"
    Then I should see success message "You have been successfully subscribed!" after subscription

  @smoke
  Scenario: TC_11: Validate subscribe functionality for Cart footer
    Then I click on Cart
    When I scroll down to the footer
    Then I should see "SUBSCRIPTION" text
    When I subscribe with email "test_unique_123@example.com"
    Then I should see success message "You have been successfully subscribed!" after subscription
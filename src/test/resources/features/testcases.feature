Feature: Test Cases Page Validation
  As a user
  I want to view the Test Cases page
  So that I can verify available test scenarios

  @smoke1
  Scenario: TC_7: Verify Test Cases Page
    Given I navigate to the homepage
    And I validate homepage is visible or not
    Then I click on Testcases Link
    And I validate "TEST CASES" title

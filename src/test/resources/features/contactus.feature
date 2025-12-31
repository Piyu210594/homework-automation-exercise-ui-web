Feature: Contact Us Functionality
  As a user
  I want to submit the Contact Us form
  So that I can reach out to the support team

  @smoke
  Scenario Outline: TC_6: Submit Contact Us form successfully
    Given I navigate to the homepage
    And I validate homepage is visible or not
    When I click on Contact Us button
    Then I should see message "GET IN TOUCH"
    When I enter contact name "<name>", email "<email>", subject "<subject>" and message "<message>"
    And I upload file "<filePath>"
    And I click on Submit button
    And I accept the alert
    Then I should see success message "Success! Your details have been submitted successfully."
    When I click on Home button
    Then I validate homepage is visible or not

    Examples:
      | name | email         | subject    | message                | filePath                                      |
      | John | john@test.com | Test Query | This is a test message | src/main/java/com/web/automation/testfile.txt |

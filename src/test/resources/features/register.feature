Feature: User Registration
  As a new user
  I want to register an account
  So that I can access the application features

  @smoke
  Scenario Outline: TC_1:E2E validation from user creation to deletion
    Given I navigate to the homepage
    And I validate homepage is visible or not

    When I click on Signup or Login button
    Then I should see "New User Signup!" message

    When I enter name "<name>"
    And I enter email "<email>"
    And I click on Signup button
    Then I should see "ENTER ACCOUNT INFORMATION" message for new user

    When I fill account details with title "<title>", password "<password>", birth_date "<birth_date>", birth_month "<birth_month>", birth_year "<birth_year>"
    And I select newsletter and special offers checkboxes
    And I fill address details with first_name "<first_name>", last_name "<last_name>", company "<company>", address_one "<address1>", address_two "<address2>", country "<country>", state "<state>", city "<city>", zipcode "<zipcode>", mobile_number "<mobile_number>"
    And I click on Create Account button
    Then I should see "ACCOUNT CREATED!" message for once new account created

    When I click on Continue button
    Then I should see "<name>"

    When I click on Delete Account button
    Then I should see "ACCOUNT DELETED!" message after delete
    And I click on Continue button
    Examples:
      | name | email                        | password    | title | birth_date | birth_month | birth_year | first_name | last_name | company | address1        | address2 | country | state   | city      | zipcode | mobile_number |
      | John | test_unique_1211@example.com | Password123 | Mr    | 10         | April       | 1995       | John       | Doe       | ABC Co  | 123 Main Street | Apt 1    | India   | Gujarat | Ahmedabad | 396001  | 9876543210    |


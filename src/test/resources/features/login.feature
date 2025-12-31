Feature: User Authentication
  As a user
  I want to login and manage my account
  So that I can access the application securely

  Background:
    Given I navigate to the homepage
    And I validate homepage is visible or not
    When I click on Signup or Login button

  @smoke
  Scenario Outline: TC_2: Login user with correct email and password

    Then I should see "Login to your account" after click on login
    When I login with email "<email>" and password "<password>"
    Then I should see "<username>"
    When I click on Delete Account button
    Then I should see "ACCOUNT DELETED!" message after delete

    Examples:
      | email                      | password    | username |
      | test_unique_12@example.com | Password123 | John     |

  @smoke
  Scenario Outline: TC_3: Login User with incorrect email and password
    When I login with email "<invalidEmail>" and password "<password>"
    And Verify error 'Your email or password is incorrect!' is visible

    Examples:
      | invalidEmail               | password    |
      | tet_uniqu3e_12@example.com | Password123 |

  @smoke
  Scenario Outline: TC_4: Login user with correct email and password
    Then I should see "Login to your account" after click on login
    When I login with email "<email>" and password "<password>"
    Then I should see "<username>"
    Then I click on Logout button
    Then I should see "Login to your account" after click on login

    Examples:
      | email                      | password    | username |
      | test_unique_12@example.com | Password123 | John     |

  @smoke
  Scenario Outline:TC_5: Register User with existing email
    Then I should see "New User Signup!" message
    When I enter name "<name>"
    And I enter registered email "<reg_email>"
    And I click on Signup button
    Then Verify error message 'Email Address already exist!' is visible

    Examples:
      | reg_email                      | password    | name |
      | test_unique_12@example.com | Password123 | John     |
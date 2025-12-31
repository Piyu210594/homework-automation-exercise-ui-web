Feature: Product Browsing and Search
  As a user
  I want to browse and search products
  So that I can view product details easily

  Background:
    Given I navigate to the homepage
    And I validate homepage is visible or not
    When I click on Products button

  @smoke
  Scenario: TC_8: Validate product page
    Then I should be navigated to ALL PRODUCTS page
    And I should see products list
    When I click on View Product of first product
    Then I should be landed on product detail page
    And I should see product details

  @smoke
  Scenario: TC_9: Validate search product functionality
    When I search for product "T-Shirt"
    Then I should see searched product for search Result
    And I should see only searched products related to "T-Shirt"
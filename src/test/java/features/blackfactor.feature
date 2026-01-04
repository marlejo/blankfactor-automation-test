Feature: Blankfactor Website Navigation and Interaction

  Scenario: Navigate to Retirement and Wealth section and verify contact page
    Given I navigate to "http://blankfactor.com"
    When I open Retirement and Wealth from Industries menu
    And I copy text from the third tile in Powering innovation section
    And I click on Let's get started button at the bottom
    Then I verify the contact page URL is "https://blankfactor.com/contact/" and the title is "Contact | Blankfactor"
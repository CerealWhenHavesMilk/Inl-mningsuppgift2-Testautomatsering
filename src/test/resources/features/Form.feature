Feature: Form






  Scenario: Successful registration
    Given I am on the registration form section of the website
    When I fill in dateofbirth "01/01/1990"
    And I fill in firstname "John"
    And I fill in lastname "Doe"
    And I fill in email "john@test.com"
    And I fill in retype email "john@test.com"
    And I fill in password "12345"
    And I fill in retype password "12345"
    And I confirm the terms and conditions
    And I confirm that im over 18
    And i confirm the ethicandconduct
    And I click the register button
    Then I should become registered

  Scenario: registration without lastname
    Given I am on the registration form section of the website
    When I fill in dateofbirth "01/01/1990"
    And I fill in firstname "John"
    And I fill in email "john@test.com"
    And I fill in retype email "john@test.com"
    And I fill in password "12345"
    And I fill in retype password "55555"
    And I confirm the terms and conditions
    And I confirm that im over 18
    And i confirm the ethicandconduct
    And I click the register button
    Then I should get an error about last name

  Scenario: registration entering not matching passwords
    Given I am on the registration form section of the website
    When I fill in dateofbirth "01/01/1990"
    And I fill in firstname "John"
    And I fill in lastname "Doe"
    And I fill in email "john@test.com"
    And I fill in retype email "john@test.com"
    And I fill in password "12345"
    And I fill in retype password "54321"
    And I confirm the terms and conditions
    And I confirm that im over 18
    And i confirm the ethicandconduct
    And I click the register button
    Then I should get an error about not matching passwords

  Scenario: registration without ticking terms and service
    Given I am on the registration form section of the website
    When I fill in dateofbirth "01/01/1990"
    And I fill in firstname "John"
    And I fill in lastname "Doe"
    And I fill in email "john@test.com"
    And I fill in retype email "john@test.com"
    And I fill in password "12345"
    And I fill in retype password "12345"
    And I confirm that im over 18
    And i confirm the ethicandconduct
    And I click the register button
    Then I should get an error about not ticking terms and conditions


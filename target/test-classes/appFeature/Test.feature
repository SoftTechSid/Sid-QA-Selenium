Feature: Orange HRM

  @Smoke @5611861
  Scenario Outline: Verify Orange HRM LogIn Functionality
    Given User is on Home page
    When user enter "<name>" and "<password>"
    Then user can click on LogIn Button
    Then user redirected to the Home Page of Orange HRM

    Examples: 
      | name  | password |
      | Admin | admin123 |

Feature: User Login
  Scenario: Successful login with valid credentials
    Given the user navigates to the login page
    When the user enters email "202334135@cibertec.pe" and password "Test@12345"
    And clicks on the login button
    #lo siguiente se a modificado ya que la web no muestra el nombre, asi que se cogio otro dato o componente
    #que muestra despues del login, especificamente 'edit account'.
    Then the user should see the option "Edit Account" in the menu on the right

  Scenario: Failed login with wrong password
    Given the user navigates to the login page
    When the user enters email "202334135@cibertec.pe" and password "wrongpass"
    And clicks on the login button
    Then the user should see the message in the login "Warning: No match for E-Mail Address and/or Password."
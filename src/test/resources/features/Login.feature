Feature: Login API
  Scenario: Login and Retrieving User Profile
    Given send "POST1" request to "/api/v1/auth/login" with payload
    |email        |password|
    |john@mail.com|changeme|
    When response status code should be 201
    And send "GET3" request to "/api/v1/auth/profile"
    Then response status code should be 200
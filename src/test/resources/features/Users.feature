Feature: User API
  Scenario: Get all users
    Given send "GET" request to "/api/v1/users"
    When response status code should be 200
    Then verification json schema "getAllUsers.json"

  Scenario: Get single user
    Given send "GET2" request to "/api/v1/users/1"
    When response status code should be 200
    Then verification json schema "getSingleUser.json"

  Scenario: Create and update user
    Given send "POST" request to "/api/v1/users/" with payload
    |name      |email      |password      |avatar     |
    |randomName|randomEmail|randomPassword|randomImage|
    When response status code should be 201
    And verification json schema "getSingleUser.json"
    And send "PUT" request to "/api/v1/users/" with payload
    |email      |name         |
    |randomEmail|updateProduct|
    And response status code should be 200
    Then verification json schema "getSingleUser.json"
Feature: Category API
  Scenario: Get all categories
    Given send "GET" request to "/api/v1/categories/"
    When response status code should be 200
    Then verification json schema "getAllCategory.json"
    
  Scenario: Get category by id
    Given send "GET" request to "/api/v1/categories/"
    When send "GET1" request to "/api/v1/categories/"
    And response status code should be 200
    Then verification json schema "postCategory.json"

  Scenario: Post, Put, and delete category
    Given send "POST" request to "/api/v1/categories/" with payload
    |name              |image      |
    |randomNameCategory|randomImage|
    When response status code should be 201
    And verification json schema "postCategory.json"
    And send "PUT" request to "/api/v1/categories/" with payload
    |name      |image      |
    |randomName|randomImage|
    And response status code should be 200
    And verification json schema "postCategory.json"
    And send "DELETE" request to "/api/v1/categories/"
    Then response status code should be 200
    

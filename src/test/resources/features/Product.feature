Feature: Product API

  Scenario: Get all products
    Given send "GET" request to "/api/v1/products"
    When response status code should be 200
    Then verification json schema "getAllProduct.json"

  Scenario: Get single product
    Given send "GET" request to "/api/v1/products"
    When send "GET1" request to "/api/v1/products/"
    And response status code should be 200
    Then verification json schema "postProduct.json"

  Scenario: Post, Put and Delete product
    Given send "POST" request to "/api/v1/products/" with payload
    |title      |price      |description|categoryId    |images      |
    |randomTitle|randomPrice|randomDesc |randomCategory|randomImages|
    When response status code should be 201
    And verification json schema "postProduct.json"
    And send "PUT" request to "/api/v1/products/" with payload
    |title         |price      |description|categoryId    |images     |
    |updateProduct|randomPrice|randomDesc |randomCategory|randomImages|
    And response status code should be 200
    And verification json schema "postProduct.json"
    And send "DELETE" request to "/api/v1/products/"
    Then response status code should be 200


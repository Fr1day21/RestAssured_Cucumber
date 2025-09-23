Feature: Filter Product API
  Scenario: Filter by title
    Given send "GET" request to "/api/v1/products/?title=Classic"
    Then response status code should be 200

  Scenario: Filter by price
    Given send "GET" request to "/api/v1/products/?price=100"
    Then response status code should be 200

  Scenario: Filter by price range
    Given send "GET" request to "/api/v1/products/?price_min=10&price_max=100"
    Then response status code should be 200

  Scenario: Filter by category
    Given send "GET" request to "/api/v1/products/?categoryId=11"
    Then response status code should be 200
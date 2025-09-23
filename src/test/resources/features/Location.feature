Feature: Locations API
  Scenario: Get all locations
    Given send "GET2" request to "/api/v1/locations"
    When response status code should be 200
    Then verification json schema "getAllLocations.json"
Feature: MongoDB Connection Verification
  As a developer
  I want to verify MongoDB connection
  So that I can ensure the test environment is working correctly

  Scenario: Successfully connect to MongoDB
    Given MongoDB container is running
    When I execute a ping command
    Then it should return a successful status

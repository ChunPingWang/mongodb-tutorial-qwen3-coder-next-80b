Feature: RDB vs MongoDB Comparison - Customer Order Data
  Compare query performance and flexibility between PostgreSQL and MongoDB

  Scenario: Store and query customer with orders in PostgreSQL
    Given PostgreSQL container is running
    When I create a customer "John Doe" with order "Order-001"
    Then I can query the customer with their orders using JOIN

  Scenario: Store and query customer with orders in MongoDB
    Given MongoDB container is running
    When I create a customer document with embedded orders
    Then I can query the customer with their orders in a single document read

  Scenario: Compare nested query syntax
    Given Both databases have customer data
    When I query customers who placed orders after "2024-01-01"
    Then PostgreSQL uses JOIN with WHERE clause
    And MongoDB uses dot notation in the query filter

  Scenario: Compare schema flexibility
    Given MongoDB collection exists
    When I add a new field "customerType" to a document without altering schema
    Then the document is saved successfully without errors

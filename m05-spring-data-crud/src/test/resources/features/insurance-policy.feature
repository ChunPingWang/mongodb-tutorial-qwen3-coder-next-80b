Feature: Insurance Policy Management
  Manage insurance policies with lifecycle operations

  Scenario: Create a new policy
    Given customer has valid insurance application
    When I create a policy with coverage 1000000
    Then policy status should be ACTIVE
    And premium amount should be calculated

  Scenario: Policy endorsement
    Given policy "POL-001" is ACTIVE
    When I add additional coverage
    Then policy should have new coverage
    And premium should be recalculated

  Scenario: Cancel policy
    Given policy "POL-001" is ACTIVE
    When I cancel the policy
    Then policy status should be CANCELLED
    And cancellation date should be recorded

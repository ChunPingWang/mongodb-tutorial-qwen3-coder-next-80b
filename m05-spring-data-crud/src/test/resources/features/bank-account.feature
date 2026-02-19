Feature: Bank Account Management
  Manage bank accounts with CRUD operations

  Scenario: Open a new account
    Given customer "C001" has passed KYC verification
    When I create a savings account with initial balance 10000
    Then account status should be ACTIVE
    And account balance should be 10000

  Scenario: Freeze an account
    Given account "A001" has status ACTIVE
    When I freeze the account due to suspicious activity
    Then account status should be FROZEN
    And withdrawal should be denied

  Scenario: Deposit money
    Given account "A001" has balance 10000
    When I deposit 5000 to the account
    Then account balance should be 15000

  Scenario: Withdraw money
    Given account "A001" has balance 10000
    When I withdraw 3000 from the account
    Then account balance should be 7000

  Scenario: Withdraw with insufficient balance
    Given account "A001" has balance 1000
    When I withdraw 5000 from the account
    Then withdrawal should be rejected with insufficient balance error
    And account balance should remain 1000

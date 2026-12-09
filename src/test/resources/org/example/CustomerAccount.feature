Feature: Manage Customer Account (EP-C1)
  As a Customer
  I want to create and read my Customer Account
  So that I can use the EV Charging Network

  Background:
    Given an empty list of Customer Accounts

  # --- US-C1.1: create Customer Account ---

  Scenario: Create a new Customer Account successfully
    When I create a Customer Account with name "Omar Alsaffouri" and email "omar@example.com"
    Then the Customer Account "omar@example.com" should exist with name "Omar Alsaffouri" and prepaid balance 0.00
    And the total number of Customer Accounts should be 1

  Scenario: Reject creating a Customer Account with a duplicate email
    Given a Customer Account with name "Omar Alsaffouri" and email "omar@example.com" already exists
    When I create a Customer Account with name "Omar Second" and email "omar@example.com"
    Then the creation should be rejected with an error message "Customer Account with this email already exists"
    And the total number of Customer Accounts should be 1

  Scenario: Reject creating a Customer Account with missing name or email
    When I create a Customer Account with name "" and email "invalid@example.com"
    Then the creation should be rejected with an error message "Name and email are required"
    And the total number of Customer Accounts should be 0

  # --- US-C1.2: read Customer Account ---

  Scenario: Read all Customer Accounts
    Given the following Customer Accounts exist:
      | name            | email              |
      | Omar Alsaffouri | omar@example.com   |
      | Adam Abdou      | adam@example.com   |
      | Enes Yildiz     | enes@example.com   |
      | Anna Schmidt    | anna@example.com   |
      | Lukas Weber     | lukas@example.com  |
    When I read all Customer Accounts
    Then the total number of Customer Accounts should be 5

  Scenario: Read a specific Customer Account by email
    Given the following Customer Accounts exist:
      | name            | email              |
      | Omar Alsaffouri | omar@example.com   |
      | Adam Abdou      | adam@example.com   |
      | Enes Yildiz     | enes@example.com   |
      | Anna Schmidt    | anna@example.com   |
      | Lukas Weber     | lukas@example.com  |
    When I read the Customer Account with email "adam@example.com"
    Then the returned Customer Account should have name "Adam Abdou", email "adam@example.com" and prepaid balance 0.00

  Scenario: Read a non-existent Customer Account
    When I read the Customer Account with email "unknown@example.com"
    Then no Customer Account should be found

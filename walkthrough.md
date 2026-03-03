# Unit and Random Testing Demo Walkthrough

This project demonstrates core concepts in software testing using a simple `BankAccount` example. It highlights the differences between traditional unit testing and modern random (property-based) testing.

## Project Structure
- `src/main/java/com/example/bank/BankAccount.java`: Core logic with balance management and overdraft protection.
- `src/test/java/com/example/bank/BankAccountTest.java`: Traditional unit tests using **JUnit 5**.
- `src/test/java/com/example/bank/BankAccountRandomTest.java`: Random/Property-based tests using **jqwik**.

## Core Logic: BankAccount
The `BankAccount` class implements basic banking operations with validation:
- **Deposit**: Ensures amount is positive.
- **Withdraw**: Ensures amount is positive and does not exceed the overdraft limit.
- **Invariants**: Balance + OverdraftLimit >= 0.

## Traditional Unit Testing (JUnit 5)
In `BankAccountTest.java`, we define specific "example" test cases:
- Testing initial state.
- Testing a specific deposit and its result.
- Testing a withdrawal that stays within limits.
- Testing a withdrawal that triggers an exception.

> [!NOTE]
> Example-based testing is excellent for verifying known scenarios and "happy paths," but it can easily miss edge cases you haven't thought of.

## Random/Property-Based Testing (jqwik)
In `BankAccountRandomTest.java`, we define **Properties** that should hold true for *any* valid input:
- `balanceNeverExceedsOverdraftLimit`: No matter the initial balance or withdrawal amount, the account should never violate its invariant.
- `depositIncreasesBalance`: Any positive deposit should increase the balance exactly by that amount.
- `sequenceOfDepositsAndWithdrawals`: Tests long sequences of random operations to ensure internal state remains consistent.

> [!TIP]
> Property-based testing generates hundreds or thousands of random inputs (including edge cases like `0.01` or very large numbers) to find counter-examples that break your logic.

## Verification Results
All tests were verified using Maven:

```bash
mvn test
```

### Test Execution Summary
- **JUnit 5 Tests**: 6 passed.
- **jqwik Properties**: 3 passed (each checking 1000 random samples).

Total: **9** tests/properties verified, encompassing thousands of individual test cases.

## Code Coverage (JaCoCo)
The project is configured with **JaCoCo** to measure how much of your code is exercised by the tests.

### Generating the Report
To generate the coverage report, run:
```bash
mvn test
```
(The report is also generated during the `verify` or `install` phases).

### Viewing the Report
After running the tests, you can find the HTML coverage report at:
`target/site/jacoco/index.html`

Open this file in your browser to see a detailed breakdown of line, branch, and instruction coverage for the `BankAccount` class. Standard unit tests and random tests together should ideally provide 100% coverage for this simple class.

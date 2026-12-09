package org.example;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class CustomerAccountStepDefinitions {

    private final CustomerAccountManager manager = CustomerAccountManager.getInstance();
    private Exception caughtException;
    private CustomerAccount selectedAccount;
    private List<CustomerAccount> retrievedAccounts;

    @Given("an empty list of Customer Accounts")
    public void anEmptyListOfCustomerAccounts() {
        manager.clear();
        caughtException = null;
        selectedAccount = null;
        retrievedAccounts = null;
    }

    @Given("a Customer Account with name {string} and email {string} already exists")
    public void aCustomerAccountWithNameAndEmailAlreadyExists(String name, String email) {
        manager.createCustomerAccount(name, email);
    }

    @Given("the following Customer Accounts exist:")
    public void theFollowingCustomerAccountsExist(DataTable dataTable) {
        var rows = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> row : rows) {
            manager.createCustomerAccount(row.get("name"), row.get("email"));
        }
    }

    @When("I create a Customer Account with name {string} and email {string}")
    public void iCreateACustomerAccountWithNameAndEmail(String name, String email) {
        try {
            caughtException = null;
            selectedAccount = manager.createCustomerAccount(name, email);
        } catch (Exception e) {
            caughtException = e;
        }
    }

    @When("I read all Customer Accounts")
    public void iReadAllCustomerAccounts() {
        retrievedAccounts = manager.readCustomerAccounts();
    }

    @When("I read the Customer Account with email {string}")
    public void iReadTheCustomerAccountWithEmail(String email) {
        selectedAccount = manager.readCustomerAccount(email);
    }

    @Then("the Customer Account {string} should exist with name {string} and prepaid balance {double}")
    public void theCustomerAccountShouldExistWithNameAndPrepaidBalance(String email, String expectedName, double expectedBalance) {
        CustomerAccount account = manager.readCustomerAccount(email);
        assertThat(account).isNotNull();
        assertThat(account.getName()).isEqualTo(expectedName);
        assertThat(account.getEmail()).isEqualTo(email);
        assertThat(account.getPrepaidBalance()).isEqualTo(expectedBalance);
    }

    @Then("the total number of Customer Accounts should be {int}")
    public void theTotalNumberOfCustomerAccountsShouldBe(int expectedCount) {
        List<CustomerAccount> listToCheck = (retrievedAccounts != null)
                ? retrievedAccounts
                : manager.readCustomerAccounts();
        assertThat(listToCheck).hasSize(expectedCount);
    }

    @Then("the creation should be rejected with an error message {string}")
    public void theCreationShouldBeRejectedWithAnErrorMessage(String expectedMessage) {
        assertThat(caughtException).isNotNull();
        assertThat(caughtException.getMessage()).isEqualTo(expectedMessage);
    }

    @Then("the returned Customer Account should have name {string}, email {string} and prepaid balance {double}")
    public void theReturnedCustomerAccountShouldHaveNameEmailAndPrepaidBalance(String expectedName, String expectedEmail, double expectedBalance) {
        assertThat(selectedAccount).isNotNull();
        assertThat(selectedAccount.getName()).isEqualTo(expectedName);
        assertThat(selectedAccount.getEmail()).isEqualTo(expectedEmail);
        assertThat(selectedAccount.getPrepaidBalance()).isEqualTo(expectedBalance);
    }

    @Then("no Customer Account should be found")
    public void noCustomerAccountShouldBeFound() {
        assertThat(selectedAccount).isNull();
    }
}

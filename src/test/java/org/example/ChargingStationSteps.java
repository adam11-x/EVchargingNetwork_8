package org.example;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class ChargingStationSteps {

    private final ChargingStationManager manager = ChargingStationManager.getInstance();
    private String errorMessage;

    @Given("an empty list of Charging Stations")
    public void anEmptyListOfChargingStations() {
        manager.clear();
        errorMessage = null;
    }

    @When("the Owner creates a Charging Station {string} with address {string}")
    public void theOwnerCreatesAChargingStation(String name, String address) {
        try {
            manager.createChargingStation(name, address);
        } catch (IllegalArgumentException e) {
            errorMessage = e.getMessage();
        }
    }

    @Given("the following Charging Stations:")
    public void theFollowingChargingStations(DataTable dataTable) {
        for (Map<String, String> row : dataTable.asMaps()) {
            manager.createChargingStation(row.get("name"), row.get("address"));
        }
    }

    @When("the Owner reads all Charging Stations")
    public void theOwnerReadsAllChargingStations() {
        manager.readChargingStations().forEach(System.out::println);
    }

    @When("the Owner reads the Charging Station {string}")
    public void theOwnerReadsTheChargingStation(String name) {
        System.out.println(manager.readChargingStation(name));
    }

    @Then("the list of Charging Stations contains {int} Charging Station(s)")
    public void theListOfChargingStationsContains(int expected) {
        assertThat(manager.readChargingStations()).hasSize(expected);
    }

    @Then("the Charging Station {string} has the address {string}")
    public void theChargingStationHasTheAddress(String name, String address) {
        ChargingStation chargingStation = manager.readChargingStation(name);
        assertThat(chargingStation).isNotNull();
        assertThat(chargingStation.getAddress()).isEqualTo(address);
    }

    @Then("the Charging Station is rejected with the message {string}")
    public void theChargingStationIsRejected(String message) {
        assertThat(errorMessage).isEqualTo(message);
    }
}
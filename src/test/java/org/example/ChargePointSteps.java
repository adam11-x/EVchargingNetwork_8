package org.example;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class ChargePointSteps {

    private final ChargingStationManager manager = ChargingStationManager.getInstance();
    private String errorMessage;

    @When("the Owner creates a Charge Point {string} with Charging Mode {string} at the Charging Station {string}")
    public void theOwnerCreatesAChargePoint(String chargePointID, String chargingMode, String chargingStationName) {
        try {
            manager.createChargePoint(chargingStationName, chargePointID, ChargingMode.valueOf(chargingMode));
        } catch (IllegalArgumentException e) {
            errorMessage = e.getMessage();
        }
    }

    @Given("the Charging Station {string} has the following Charge Points:")
    public void theChargingStationHasTheFollowingChargePoints(String chargingStationName, DataTable dataTable) {
        for (Map<String, String> row : dataTable.asMaps()) {
            manager.createChargePoint(chargingStationName, row.get("chargePointID"),
                    ChargingMode.valueOf(row.get("chargingMode")));
        }
    }

    @Given("the following Charging Stations with Charge Points:")
    public void theFollowingChargingStationsWithChargePoints(DataTable dataTable) {
        for (Map<String, String> row : dataTable.asMaps()) {
            String name = row.get("chargingStation");
            if (manager.readChargingStation(name) == null) {
                manager.createChargingStation(name, row.get("address"));
            }
            manager.createChargePoint(name, row.get("chargePointID"),
                    ChargingMode.valueOf(row.get("chargingMode")));
        }
    }

    @When("the Owner reads the Charge Points of the Charging Station {string}")
    public void theOwnerReadsTheChargePoints(String chargingStationName) {
        manager.readChargePoints(chargingStationName).forEach(System.out::println);
    }

    @Then("the Charging Station {string} has {int} Charge Point(s)")
    public void theChargingStationHasChargePoints(String chargingStationName, int expected) {
        assertThat(manager.readChargePoints(chargingStationName)).hasSize(expected);
    }

    @Then("the Charge Point {string} has the Charging Mode {string} and the Operating Status {string}")
    public void theChargePointHasModeAndStatus(String chargePointID, String chargingMode, String operatingStatus) {
        ChargePoint chargePoint = manager.readChargePoint(chargePointID);
        assertThat(chargePoint).isNotNull();
        assertThat(chargePoint.getChargingMode()).isEqualTo(ChargingMode.valueOf(chargingMode));
        assertThat(chargePoint.getOperatingStatus()).isEqualTo(OperatingStatus.valueOf(operatingStatus));
    }

    @Then("the Charge Point is rejected with the message {string}")
    public void theChargePointIsRejected(String message) {
        assertThat(errorMessage).isEqualTo(message);
    }

    @Then("every Charging Station has between {int} and {int} Charge Points")
    public void everyChargingStationHasBetween(int min, int max) {
        for (ChargingStation chargingStation : manager.readChargingStations()) {
            assertThat(chargingStation.getChargePoints().size()).isBetween(min, max);
        }
    }
}
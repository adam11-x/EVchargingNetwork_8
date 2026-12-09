package org.example;

import java.util.ArrayList;
import java.util.List;

public class ChargingStationManager {

    private static ChargingStationManager instance;
    private final List<ChargingStation> chargingStations = new ArrayList<>();

    private ChargingStationManager() {
    }

    public static ChargingStationManager getInstance() {
        if (instance == null) {
            instance = new ChargingStationManager();
        }
        return instance;
    }

    public ChargingStation createChargingStation(String name, String address) {
        if (name == null || name.isBlank() || address == null || address.isBlank()) {
            throw new IllegalArgumentException("Name and address are required");
        }
        if (readChargingStation(name) != null) {
            throw new IllegalArgumentException("Charging Station name already exists");
        }
        ChargingStation chargingStation = new ChargingStation(name, address);
        chargingStations.add(chargingStation);
        return chargingStation;
    }

    public List<ChargingStation> readChargingStations() {
        return List.copyOf(chargingStations);
    }

    public ChargingStation readChargingStation(String name) {
        for (ChargingStation chargingStation : chargingStations) {
            if (chargingStation.getName().equals(name)) {
                return chargingStation;
            }
        }
        return null;
    }

    public void clear() {
        chargingStations.clear();
    }

    public ChargePoint createChargePoint(String chargingStationName, String chargePointID, ChargingMode chargingMode) {
        ChargingStation chargingStation = readChargingStation(chargingStationName);
        if (chargingStation == null) {
            throw new IllegalArgumentException("Charging Station not found");
        }
        ChargePoint chargePoint = new ChargePoint(chargePointID, chargingMode);
        chargingStation.addChargePoint(chargePoint);
        return chargePoint;
    }

    public List<ChargePoint> readChargePoints(String chargingStationName) {
        ChargingStation chargingStation = readChargingStation(chargingStationName);
        if (chargingStation == null) {
            throw new IllegalArgumentException("Charging Station not found");
        }
        return chargingStation.getChargePoints();
    }

    public ChargePoint readChargePoint(String chargePointID) {
        for (ChargingStation chargingStation : chargingStations) {
            for (ChargePoint chargePoint : chargingStation.getChargePoints()) {
                if (chargePoint.getChargePointID().equals(chargePointID)) {
                    return chargePoint;
                }
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return "ChargingStationManager{chargingStations=" + chargingStations + "}";
    }
}
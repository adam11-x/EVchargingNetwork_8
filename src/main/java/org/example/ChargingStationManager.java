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

    @Override
    public String toString() {
        return "ChargingStationManager{chargingStations=" + chargingStations + "}";
    }
}
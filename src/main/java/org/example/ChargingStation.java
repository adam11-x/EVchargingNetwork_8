package org.example;

import java.util.ArrayList;
import java.util.List;

public class ChargingStation {

    public static final int MAX_CHARGE_POINTS = 5;

    private String name;
    private String address;
    private final List<ChargePoint> chargePoints = new ArrayList<>();

    public ChargingStation(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public ChargingStation setName(String name) {
        this.name = name;
        return this;
    }

    public String getAddress() {
        return address;
    }

    public ChargingStation setAddress(String address) {
        this.address = address;
        return this;
    }

    public List<ChargePoint> getChargePoints() {
        return List.copyOf(chargePoints);
    }

    void addChargePoint(ChargePoint chargePoint) {
        if (chargePoints.size() >= MAX_CHARGE_POINTS) {
            throw new IllegalArgumentException("A Charging Station can have at most 5 Charge Points");
        }
        chargePoints.add(chargePoint);
    }

    @Override
    public String toString() {
        return "ChargingStation{name='" + name + "', address='" + address + "', chargePoints=" + chargePoints + "}";
    }
}
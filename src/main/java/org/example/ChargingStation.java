package org.example;

public class ChargingStation {

    private String name;
    private String address;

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

    @Override
    public String toString() {
        return "ChargingStation{name='" + name + "', address='" + address + "'}";
    }
}
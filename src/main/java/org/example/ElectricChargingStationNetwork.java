package org.example;

public class ElectricChargingStationNetwork {

    public static void main(String[] args) {
        ChargingStationManager stations = ChargingStationManager.getInstance();
        CustomerAccountManager customers = CustomerAccountManager.getInstance();

        stations.createChargingStation("Wien Hauptbahnhof", "Am Hauptbahnhof 1, 1100 Wien");
        stations.createChargePoint("Wien Hauptbahnhof", "WHB-01", ChargingMode.AC);
        stations.createChargePoint("Wien Hauptbahnhof", "WHB-02", ChargingMode.DC);

        stations.createChargingStation("Wien Mitte", "Landstrasser Hauptstrasse 1, 1030 Wien");
        stations.createChargePoint("Wien Mitte", "WMI-01", ChargingMode.AC);
        stations.createChargePoint("Wien Mitte", "WMI-02", ChargingMode.AC);
        stations.createChargePoint("Wien Mitte", "WMI-03", ChargingMode.DC);

        customers.createCustomerAccount("Anna Huber", "anna.huber@mail.at");
        customers.createCustomerAccount("Lukas Gruber", "lukas.gruber@mail.at");

        System.out.println("=== Charging Stations ===");
        stations.readChargingStations().forEach(System.out::println);

        System.out.println("=== Customer Accounts ===");
        customers.readCustomerAccounts().forEach(System.out::println);
    }
}

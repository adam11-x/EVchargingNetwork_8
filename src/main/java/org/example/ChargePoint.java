package org.example;

public class ChargePoint {

    private final String chargePointID;
    private ChargingMode chargingMode;
    private OperatingStatus operatingStatus;

    public ChargePoint(String chargePointID, ChargingMode chargingMode) {
        this.chargePointID = chargePointID;
        this.chargingMode = chargingMode;
        this.operatingStatus = OperatingStatus.AVAILABLE;
    }

    public String getChargePointID() {
        return chargePointID;
    }

    public ChargingMode getChargingMode() {
        return chargingMode;
    }

    public ChargePoint setChargingMode(ChargingMode chargingMode) {
        this.chargingMode = chargingMode;
        return this;
    }

    public OperatingStatus getOperatingStatus() {
        return operatingStatus;
    }

    public ChargePoint setOperatingStatus(OperatingStatus operatingStatus) {
        this.operatingStatus = operatingStatus;
        return this;
    }

    @Override
    public String toString() {
        return "ChargePoint{id='" + chargePointID + "', mode=" + chargingMode + ", status=" + operatingStatus + "}";
    }
}
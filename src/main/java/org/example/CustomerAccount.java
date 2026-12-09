package org.example;


public class CustomerAccount {
    private String name;
    private String email;
    private double prepaidBalance;

    // Konstruktor: Jeder neue Account startet laut US-C1.1 mit 0.00 Guthaben
    public CustomerAccount(String name, String email) {
        this.name = name;
        this.email = email;
        this.prepaidBalance = 0.00;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public double getPrepaidBalance() {
        return prepaidBalance;
    }

    public void setPrepaidBalance(double prepaidBalance) {
        this.prepaidBalance = prepaidBalance;
    }

    @Override
    public String toString() {
        return "CustomerAccount{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", prepaidBalance=" + String.format("%.2f", prepaidBalance) +
                '}';
    }
}


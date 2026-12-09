package org.example;

import java.util.ArrayList;
import java.util.List;

public class CustomerAccountManager {
    private static CustomerAccountManager instance;
    private final List<CustomerAccount> accounts;

    private CustomerAccountManager() {
        this.accounts = new ArrayList<>();
    }

    // Singleton-Methode: Gibt immer dieselbe Instanz zurück
    public static synchronized CustomerAccountManager getInstance() {
        if (instance == null) {
            instance = new CustomerAccountManager();
        }
        return instance;
    }

    // Leert die Liste vor jedem Test
    public void clear() {
        accounts.clear();
    }

    // US-C1.1: Neuen Account anlegen (prüft auf leere Felder und doppelte E-Mail)
    public CustomerAccount createCustomerAccount(String name, String email) {
        if (name == null || name.isBlank() || email == null || email.isBlank()) {
            throw new IllegalArgumentException("Name and email are required");
        }
        if (readCustomerAccount(email) != null) {
            throw new IllegalArgumentException("Customer Account with this email already exists");
        }
        CustomerAccount account = new CustomerAccount(name, email);
        accounts.add(account);
        return account;
    }

    // US-C1.2: Einen bestimmten Account anhand der E-Mail suchen
    public CustomerAccount readCustomerAccount(String email) {
        if (email == null) {
            return null;
        }
        return accounts.stream()
                .filter(acc -> acc.getEmail().equalsIgnoreCase(email))
                .findFirst()
                .orElse(null);
    }

    // US-C1.2: Alle Accounts als Liste zurückgeben
    public List<CustomerAccount> readCustomerAccounts() {
        return new ArrayList<>(accounts);
    }
}

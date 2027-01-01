
package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    public String validateCustomer(
            String name,
            String country,
            int age,
            boolean active) {

        if (name == null || name.isEmpty()) {
            return "INVALID";
        }

        if (country == null || country.isEmpty()) {
            return "INVALID";
        }

        if (age < 18) {
            return "INVALID";
        }

        if (!active) {
            return "INACTIVE";
        }

        if (country.equalsIgnoreCase("US")) {
            return "DOMESTIC";
        } else if (country.equalsIgnoreCase("IN")) {
            return "INTERNATIONAL";
        } else if (country.equalsIgnoreCase("UK")) {
            return "INTERNATIONAL";
        } else {
            return "INTERNATIONAL";
        }
    }

    public double calculateRiskScore(int transactionCount) {
        if (transactionCount < 0) {
            return 0;
        }

        if (transactionCount < 5) {
            return 10;
        } else if (transactionCount < 10) {
            return 30;
        } else if (transactionCount < 20) {
            return 60;
        } else {
            return 90;
        }
    }

    private String legacyStatus() {
        return "UNKNOWN";
    }
}

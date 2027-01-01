package com.example.demo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CustomerServiceTest {

    private final CustomerService customerService =
            new CustomerService();

    @Test
    void shouldIdentifyDomesticCustomer() {

        String result = customerService.validateCustomer(
                "John", "US", 30, true);

        assertEquals("DOMESTIC", result);
    }

    @Test
    void shouldRejectUnderageCustomer() {

        String result = customerService.validateCustomer(
                "John", "US", 16, true);

        assertEquals("INVALID", result);
    }

    @Test
    void shouldIdentifyInactiveCustomer() {

        String result = customerService.validateCustomer(
                "John", "US", 30, false);

        assertEquals("INACTIVE", result);
    }

    @Test
    void shouldCalculateHighRiskScore() {

        double result =
                customerService.calculateRiskScore(25);

        assertEquals(90, result);
    }

    @Test
    void shouldReturnZeroForNegativeTransactions() {

        double result =
                customerService.calculateRiskScore(-1);

        assertEquals(0, result);
    }
    @Test
void shouldRejectNullName() {
    assertEquals("INVALID",
        customerService.validateCustomer(
            null, "US", 30, true));
}

@Test
void shouldRejectEmptyName() {
    assertEquals("INVALID",
        customerService.validateCustomer(
            "", "US", 30, true));
}

@Test
void shouldRejectNullCountry() {
    assertEquals("INVALID",
        customerService.validateCustomer(
            "John", null, 30, true));
}

@Test
void shouldRejectEmptyCountry() {
    assertEquals("INVALID",
        customerService.validateCustomer(
            "John", "", 30, true));
}

@Test
void shouldIdentifyInternationalCustomer() {
    assertEquals("INTERNATIONAL",
        customerService.validateCustomer(
            "John", "IN", 30, true));
}

@Test
void shouldCalculateMediumRiskScore() {
    assertEquals(30,
        customerService.calculateRiskScore(7));
}

@Test
void shouldCalculateLowRiskScore() {
    assertEquals(10,
        customerService.calculateRiskScore(2));
}

@Test
void shouldCalculateElevatedRiskScore() {
    assertEquals(60,
        customerService.calculateRiskScore(15));
}

}


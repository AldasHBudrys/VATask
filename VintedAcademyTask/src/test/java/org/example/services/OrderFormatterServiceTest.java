package org.example.services;

import org.example.models.Order;
import org.example.prices.enums.Provider;
import org.example.prices.enums.Size;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class OrderFormatterServiceTest {
    @Test
    void formatsOutputCorrectly() {
        OrderFormatterService formatter = new OrderFormatterService();

        Order order = new Order(
                LocalDate.of(2025, 1, 1),
                Size.S,
                Provider.LP,
                BigDecimal.valueOf(1.50)
        );

        order.applyDiscount(BigDecimal.valueOf(0.50));

        String originalLine = "2025-01-01 S LP";

        String expected = originalLine + " " + order.formatOutput();

        String result = formatter.format(originalLine, order);

        assertEquals(expected, result);
    }
}

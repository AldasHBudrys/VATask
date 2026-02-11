package org.example.services;

import org.example.models.Order;
import org.example.prices.PriceTableFrance;
import org.example.prices.enums.Provider;
import org.example.prices.enums.Size;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class OrderLineProcessorServiceTest {

    private OrderLineProcessorService processor;
    private OrderFormatterService formatter;

    @BeforeEach
    void setUp() {
        processor = new OrderLineProcessorService(new DiscountService());
        formatter = new OrderFormatterService();
    }

    @Test
    void processesValidLineCorrectly() {
        String line = "2025-01-01 S LP";

        String result = processor.process(line);

        Order expectedOrder = new Order(
                LocalDate.of(2025, 1, 1),
                Size.S,
                Provider.LP,
                PriceTableFrance.getPrice(Provider.LP, Size.S).orElseThrow()
        );

        new DiscountService().applyRules(expectedOrder);

        String expected = formatter.format(line, expectedOrder);

        assertEquals(expected, result);
    }

    @Test
    void marksInvalidLineAsIgnored() {
        String line = "invalid-line";

        String result = processor.process(line);

        Order ignored = Order.ignored(line);
        String expected = formatter.format(line, ignored);

        assertEquals(expected, result);
    }

    @Test
    void handlesUnknownPrice() {
        String line = "2025-01-01 XL LP";

        String result = processor.process(line);

        Order ignored = Order.ignored(line);
        String expected = formatter.format(line, ignored);

        assertEquals(expected, result);
    }
}

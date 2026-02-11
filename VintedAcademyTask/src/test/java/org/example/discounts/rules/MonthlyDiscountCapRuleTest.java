package org.example.discounts.rules;

import org.example.discounts.MonthlyDiscountState;
import org.example.models.Order;
import org.example.prices.enums.Provider;
import org.example.prices.enums.Size;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;

import static org.junit.jupiter.api.Assertions.*;

class MonthlyDiscountCapRuleTest {

    private MonthlyDiscountState state;
    private MonthlyDiscountCapRule rule;

    @BeforeEach
    void setUp() {
        state = new MonthlyDiscountState();
        rule = new MonthlyDiscountCapRule();
    }

    @Test
    void appliesDiscountWithinLimit() {
        LocalDate date = LocalDate.of(2025, 12, 1);
        Order order = new Order(date, Size.S, Provider.LP, BigDecimal.valueOf(5.0));

        order.applyDiscount(BigDecimal.valueOf(6.0));

        rule.apply(order, state);

        assertEquals(0, order.getDiscount().compareTo(BigDecimal.valueOf(6.0)),
                "Discount should remain 6.0");
        assertEquals(0, state.getUsedDiscount(YearMonth.from(date)).compareTo(BigDecimal.valueOf(6.0)),
                "Used discount should be 6.0");
    }

    @Test
    void capsDiscountAtTenEuro() {
        LocalDate date = LocalDate.of(2025, 12, 1);

        Order order1 = new Order(date, Size.S, Provider.LP, BigDecimal.valueOf(5.0));
        order1.applyDiscount(BigDecimal.valueOf(6.0));
        rule.apply(order1, state);

        Order order2 = new Order(date, Size.M, Provider.MR, BigDecimal.valueOf(5.0));
        order2.applyDiscount(BigDecimal.valueOf(6.0));
        rule.apply(order2, state);

        assertEquals(0, order1.getDiscount().compareTo(BigDecimal.valueOf(6.0)),
                "First order discount should remain 6.0");

        assertEquals(0, order2.getDiscount().compareTo(BigDecimal.valueOf(4.0)),
                "Second order discount should be capped at 4.0");

        assertEquals(0, state.getUsedDiscount(YearMonth.from(date)).compareTo(BigDecimal.TEN),
                "Total used discount should be 10.0");
    }

    @Test
    void noDiscountWhenLimitReached() {
        LocalDate date = LocalDate.of(2025, 12, 1);
        YearMonth month = YearMonth.from(date);

        state.addUsedDiscount(month, BigDecimal.TEN);

        Order order = new Order(date, Size.S, Provider.LP, BigDecimal.valueOf(5.0));
        order.applyDiscount(BigDecimal.valueOf(3.0));

        rule.apply(order, state);

        assertEquals(0, order.getDiscount().compareTo(BigDecimal.ZERO),
                "Discount should be zero when cap reached");
        assertEquals(0, state.getUsedDiscount(month).compareTo(BigDecimal.TEN),
                "Used discount should remain 10.0");
    }
}

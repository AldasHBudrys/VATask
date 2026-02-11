package org.example.discounts.rules;

import org.example.discounts.MonthlyDiscountState;
import org.example.models.Order;
import org.example.prices.enums.Provider;
import org.example.prices.enums.Size;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SmallPackageLowestPriceRuleTest {

    private MonthlyDiscountState state;
    private SmallPackageLowestPriceRule rule;

    @BeforeEach
    void setUp() {
        state = new MonthlyDiscountState();
        rule = new SmallPackageLowestPriceRule();
    }

    @Test
    void appliesDiscountWhenAboveLowestSPrice() {
        LocalDate date = LocalDate.of(2025, 12, 1);
        Order order = new Order(date, Size.S, Provider.MR, BigDecimal.valueOf(2.0));

        rule.apply(order, state);

        assertEquals(0, order.getDiscount().compareTo(BigDecimal.valueOf(0.5)),
                "Discount should be 0.50 for Size.S above lowest price");
    }

    @Test
    void noDiscountWhenAtLowestSPrice() {
        LocalDate date = LocalDate.of(2025, 12, 1);
        Order order = new Order(date, Size.S, Provider.LP, BigDecimal.valueOf(1.50));

        rule.apply(order, state);

        assertEquals(0, order.getDiscount().compareTo(BigDecimal.ZERO),
                "Discount should be zero for Size.S at lowest price");
    }

    @Test
    void noDiscountForNonSSize() {
        LocalDate date = LocalDate.of(2025, 12, 1);
        Order orderM = new Order(date, Size.M, Provider.LP, BigDecimal.valueOf(4.9));
        Order orderL = new Order(date, Size.L, Provider.MR, BigDecimal.valueOf(4.0));

        rule.apply(orderM, state);
        rule.apply(orderL, state);

        assertEquals(0, orderM.getDiscount().compareTo(BigDecimal.ZERO),
                "Discount should be zero for non-S size");
        assertEquals(0, orderL.getDiscount().compareTo(BigDecimal.ZERO),
                "Discount should be zero for non-S size");
    }
}

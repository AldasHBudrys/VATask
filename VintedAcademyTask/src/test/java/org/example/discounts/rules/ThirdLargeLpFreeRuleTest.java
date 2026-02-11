package org.example.discounts.rules;

import org.example.discounts.MonthlyDiscountState;
import org.example.models.Order;
import org.example.prices.enums.Provider;
import org.example.prices.enums.Size;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ThirdLargeLpFreeRuleTest {

    private MonthlyDiscountState state;
    private ThirdLargeLpFreeRule rule;

    @BeforeEach
    void setUp() {
        state = new MonthlyDiscountState();
        rule = new ThirdLargeLpFreeRule();
    }

    @Test
    void thirdLargeLpOrderIsFree() {
        LocalDate date = LocalDate.of(2025, 12, 1);

        Order o1 = new Order(date, Size.L, Provider.LP, BigDecimal.valueOf(6.9));
        Order o2 = new Order(date, Size.L, Provider.LP, BigDecimal.valueOf(6.9));
        Order o3 = new Order(date, Size.L, Provider.LP, BigDecimal.valueOf(6.9));

        rule.apply(o1, state);
        rule.apply(o2, state);
        rule.apply(o3, state);

        assertEquals(0, o1.getDiscount().compareTo(BigDecimal.ZERO), "First order should not get discount");
        assertEquals(0, o2.getDiscount().compareTo(BigDecimal.ZERO), "Second order should not get discount");
        assertEquals(0, o3.getFinalPrice().compareTo(BigDecimal.ZERO), "Third order should be free");
        assertEquals(0, o3.getDiscount().compareTo(BigDecimal.valueOf(6.9)), "Third order discount equals base price");
    }

    @Test
    void countResetsNextMonth() {
        LocalDate march = LocalDate.of(2025, 3, 1);
        LocalDate april = LocalDate.of(2025, 4, 1);

        Order m1 = new Order(march, Size.L, Provider.LP, BigDecimal.valueOf(6.9));
        Order m2 = new Order(march, Size.L, Provider.LP, BigDecimal.valueOf(6.9));
        Order m3 = new Order(march, Size.L, Provider.LP, BigDecimal.valueOf(6.9));

        rule.apply(m1, state);
        rule.apply(m2, state);
        rule.apply(m3, state);

        assertEquals(0, m3.getDiscount().compareTo(BigDecimal.valueOf(6.9)), "Third March order should be free");

        Order a1 = new Order(april, Size.L, Provider.LP, BigDecimal.valueOf(6.9));
        Order a2 = new Order(april, Size.L, Provider.LP, BigDecimal.valueOf(6.9));
        Order a3 = new Order(april, Size.L, Provider.LP, BigDecimal.valueOf(6.9));

        rule.apply(a1, state);
        rule.apply(a2, state);
        rule.apply(a3, state);

        assertEquals(0, a3.getDiscount().compareTo(BigDecimal.valueOf(6.9)), "Third April order should be free");
    }

    @Test
    void nonLpOrNonLargeOrdersNotAffected() {
        LocalDate date = LocalDate.of(2025, 12, 1);

        Order o1 = new Order(date, Size.M, Provider.LP, BigDecimal.valueOf(4.9));
        Order o2 = new Order(date, Size.L, Provider.MR, BigDecimal.valueOf(4.0));
        Order o3 = new Order(date, Size.M, Provider.MR, BigDecimal.valueOf(3.0));

        rule.apply(o1, state);
        rule.apply(o2, state);
        rule.apply(o3, state);

        assertEquals(0, o1.getDiscount().compareTo(BigDecimal.ZERO));
        assertEquals(0, o2.getDiscount().compareTo(BigDecimal.ZERO));
        assertEquals(0, o3.getDiscount().compareTo(BigDecimal.ZERO));
    }
}

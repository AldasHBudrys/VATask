package org.example.discounts.rules;

import org.example.discounts.MonthlyDiscountState;
import org.example.discounts.DiscountRule;
import org.example.models.Order;

import java.math.BigDecimal;
import java.time.YearMonth;

public class MonthlyDiscountCapRule implements DiscountRule {

    @Override
    public void apply(Order order, MonthlyDiscountState state) {
        if (!order.isValid() || order.isIgnored()) return;

        YearMonth month = YearMonth.from(order.getDate());

        BigDecimal remaining = state.getRemainingDiscount(month);
        BigDecimal currentDiscount = order.getDiscount();

        if (remaining.compareTo(BigDecimal.ZERO) <= 0 && currentDiscount.compareTo(BigDecimal.ZERO) > 0) {
            order.applyDiscount(currentDiscount.negate());
            return;
        }

        if (currentDiscount.compareTo(remaining) > 0) {
            BigDecimal excess = currentDiscount.subtract(remaining);
            order.applyDiscount(excess.negate());
            state.addUsedDiscount(month, remaining);
        } else {
            state.addUsedDiscount(month, currentDiscount);
        }
    }
}

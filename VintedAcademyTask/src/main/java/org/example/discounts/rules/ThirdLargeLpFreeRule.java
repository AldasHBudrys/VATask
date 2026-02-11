package org.example.discounts.rules;

import org.example.discounts.MonthlyDiscountState;
import org.example.discounts.DiscountRule;
import org.example.models.Order;
import org.example.prices.enums.Size;
import org.example.prices.enums.Provider;

import java.math.BigDecimal;
import java.time.YearMonth;

public class ThirdLargeLpFreeRule implements DiscountRule {

    @Override
    public void apply(Order order, MonthlyDiscountState state) {
        if (!order.isValid() || order.isIgnored()) return;

        if (order.getSize() != Size.L || order.getProvider() != Provider.LP) return;

        YearMonth month = YearMonth.from(order.getDate());

        state.incrementLargeLpCount(month);
        int count = state.getLargeLpCount(month);

        if (count == 3) {
            BigDecimal fullPrice = order.getBasePrice();
            order.applyDiscount(fullPrice);
        }
    }
}

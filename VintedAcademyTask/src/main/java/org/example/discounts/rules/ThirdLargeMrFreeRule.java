package org.example.discounts.rules;

import org.example.discounts.DiscountRule;
import org.example.discounts.MonthlyDiscountState;
import org.example.models.Order;
import org.example.prices.enums.Provider;
import org.example.prices.enums.Size;

import java.math.BigDecimal;
import java.time.YearMonth;

public class ThirdLargeMrFreeRule implements DiscountRule {

    @Override
    public void apply(Order order, MonthlyDiscountState state) {
        if (!order.isValid() || order.isIgnored()) return;

        if (order.getSize() != Size.L || order.getProvider() != Provider.MR) return;

        YearMonth month = YearMonth.from(order.getDate());

        state.incrementLargeMrCount(month);
        int count = state.getLargeMrCount(month);

        if (count == 3) {
            BigDecimal fullPrice = order.getBasePrice();
            order.applyDiscount(fullPrice);
        }
    }
}

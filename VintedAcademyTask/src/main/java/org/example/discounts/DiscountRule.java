package org.example.discounts;

import org.example.models.Order;

public interface DiscountRule {
    void apply(Order order, MonthlyDiscountState state);
}

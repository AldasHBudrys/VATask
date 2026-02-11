package org.example.services;

import org.example.discounts.DiscountRule;
import org.example.discounts.MonthlyDiscountState;
import org.example.discounts.rules.*;
import org.example.models.Order;

import java.util.ArrayList;
import java.util.List;

public class DiscountService {

    private final List<DiscountRule> rules = new ArrayList<>();
    private final MonthlyDiscountState state = new MonthlyDiscountState();
    private final MonthlyDiscountCapRule monthlyCapRule = new MonthlyDiscountCapRule();

    public DiscountService() {
        rules.add(new SmallPackageLowestPriceRule());
        rules.add(new ThirdLargeLpFreeRule());
        rules.add(new ThirdLargeMrFreeRule());
        rules.add(new MediumPackageLowestPriceRule());
    }

    public void applyRules(Order order) {
        for (DiscountRule rule : rules) {
            rule.apply(order, state);
        }

        monthlyCapRule.apply(order, state);
    }
}

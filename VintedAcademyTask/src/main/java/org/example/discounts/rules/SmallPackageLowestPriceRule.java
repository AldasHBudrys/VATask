package org.example.discounts.rules;

import org.example.discounts.MonthlyDiscountState;
import org.example.discounts.DiscountRule;
import org.example.models.Order;
import org.example.prices.PriceTableFrance;
import org.example.prices.enums.Size;

import java.math.BigDecimal;
import java.util.Optional;

public class SmallPackageLowestPriceRule implements DiscountRule {

    @Override
    public void apply(Order order, MonthlyDiscountState state) {
        if (order.getSize() != Size.S) return;

        Optional<BigDecimal> lowestPriceOpt = PriceTableFrance.getLowestPriceForSize(Size.S);
        if (lowestPriceOpt.isEmpty()) return;

        BigDecimal lowestSPrice = lowestPriceOpt.get();
        BigDecimal currentPrice = order.getBasePrice();

        if (currentPrice.compareTo(lowestSPrice) <= 0) return;

        BigDecimal discount = currentPrice.subtract(lowestSPrice);
        order.applyDiscount(discount);
    }
}

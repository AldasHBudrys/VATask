package org.example.discounts;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.HashMap;
import java.util.Map;

public class MonthlyDiscountState {

    private final Map<YearMonth, Integer> largeMrCountPerMonth = new HashMap<>();
    private final Map<YearMonth, Integer> largeLpCountPerMonth = new HashMap<>();
    private final Map<YearMonth, BigDecimal> discountUsedPerMonth = new HashMap<>();

    private static final BigDecimal MAX_DISCOUNT = BigDecimal.valueOf(10.0);

    public int getLargeLpCount(YearMonth month) {
        return largeLpCountPerMonth.getOrDefault(month, 0);
    }

    public void incrementLargeLpCount(YearMonth month) {
        largeLpCountPerMonth.put(month, getLargeLpCount(month) + 1);
    }

    public int getLargeMrCount(YearMonth month) {
        return largeMrCountPerMonth.getOrDefault(month, 0);
    }

    public void incrementLargeMrCount(YearMonth month) {
        largeMrCountPerMonth.put(month, getLargeMrCount(month) + 1);
    }

    public BigDecimal getUsedDiscount(YearMonth month) {
        return discountUsedPerMonth.getOrDefault(month, BigDecimal.ZERO);
    }

    public void addUsedDiscount(YearMonth month, BigDecimal discount) {
        BigDecimal updated = getUsedDiscount(month).add(discount);
        discountUsedPerMonth.put(month, updated);
    }

    public BigDecimal getRemainingDiscount(YearMonth month) {
        BigDecimal remaining = MAX_DISCOUNT.subtract(getUsedDiscount(month));
        return remaining.max(BigDecimal.ZERO);
    }
}

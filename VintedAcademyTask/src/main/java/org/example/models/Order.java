package org.example.models;

import org.example.prices.enums.Provider;
import org.example.prices.enums.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Order {
    private final LocalDate date;
    private final Size size;
    private final Provider provider;

    private BigDecimal basePrice;
    private BigDecimal discount = BigDecimal.ZERO;

    private boolean valid = true;
    private boolean ignored = false;

    public Order(LocalDate date, Size size, Provider provider, BigDecimal basePrice) {
        this.date = date;
        this.size = size;
        this.provider = provider;
        this.basePrice = basePrice;
    }

    public static Order ignored(String originalLine) {
        Order order = new Order(null, null, null, BigDecimal.ZERO);
        order.ignored = true;
        order.valid = false;
        return order;
    }

    public LocalDate getDate() { return date; }
    public Size getSize() { return size; }
    public Provider getProvider() { return provider; }
    public BigDecimal getBasePrice() { return basePrice; }
    public BigDecimal getDiscount() { return discount; }

    public BigDecimal getFinalPrice() {
        BigDecimal finalPrice = basePrice.subtract(discount);
        return finalPrice.max(BigDecimal.ZERO);
    }

    public boolean isValid() { return valid; }
    public boolean isIgnored() { return ignored; }

    public void applyDiscount(BigDecimal amount) {
        discount = discount.add(amount);
    }

    public void setBasePrice(BigDecimal price) {
        this.basePrice = price;
    }

    public String formatOutput() {
        if (ignored) return "Ignored\n";

        String discountStr = discount.compareTo(BigDecimal.ZERO) > 0
                ? String.format("%.2f", discount)
                : "-";

        return String.format("%.2f %s", getFinalPrice(), discountStr) + "\n";
    }
}

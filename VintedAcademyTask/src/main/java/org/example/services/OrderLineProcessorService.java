package org.example.services;

import org.example.models.Order;
import org.example.prices.PriceTableFrance;
import org.example.prices.enums.Provider;
import org.example.prices.enums.Size;
import org.example.utils.Utility;

import java.math.BigDecimal;
import java.time.LocalDate;

public class OrderLineProcessorService {

    private final DiscountService discountService;
    private final OrderFormatterService formatter = new OrderFormatterService();

    public OrderLineProcessorService(DiscountService discountService) {
        this.discountService = discountService;
    }

    public String process(String line) {

        String[] parts = line.trim().split("\\s+");

        if (!Utility.isValidOrder(parts)) {
            Order ignored = Order.ignored(line);
            return formatter.format(line, ignored);
        }

        LocalDate date = Utility.parseDate(parts[0]);
        Size size = Size.valueOf(parts[1]);
        Provider provider = Provider.valueOf(parts[2]);

        BigDecimal basePrice = PriceTableFrance.getPrice(provider, size)
                .orElseThrow(() ->
                        new IllegalStateException("Missing price for " + provider + " " + size));

        Order order = new Order(date, size, provider, basePrice);

        discountService.applyRules(order);

        return formatter.format(line, order);
    }
}

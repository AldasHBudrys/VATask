package org.example.services;

import org.example.models.Order;

public class OrderFormatterService {

    public String format(String originalLine, Order order) {
        return originalLine + " " + order.formatOutput();
    }
}

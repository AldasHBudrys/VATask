package org.example.utils;

import org.example.prices.PriceTableFrance;
import org.example.prices.enums.Provider;
import org.example.prices.enums.Size;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Optional;

public class Utility {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

    public static boolean isValidDate(String date) {
        try {
            LocalDate.parse(date, DATE_FORMATTER);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    public static boolean isValidPackageSize(String sizeStr) {
        try {
            Size.valueOf(sizeStr);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    public static boolean isValidProvider(String providerStr) {
        try {
            Provider.valueOf(providerStr);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    public static boolean isValidOrder(String[] parts) {
        if (parts.length != 3) return false;

        if (!isValidDate(parts[0])) return false;

        Size size;
        Provider provider;
        try {
            size = Size.valueOf(parts[1]);
            provider = Provider.valueOf(parts[2]);
        } catch (IllegalArgumentException e) {
            return false;
        }

        Optional<BigDecimal> price = PriceTableFrance.getPrice(provider, size);
        return price.isPresent();
    }

    public static YearMonth getMonthKey(LocalDate date) {
        return YearMonth.from(date);
    }

    public static String formatPrice(BigDecimal price) {
        return price.setScale(2, RoundingMode.HALF_UP).toString();
    }

    public static LocalDate parseDate(String date) {
        return LocalDate.parse(date, DATE_FORMATTER);
    }
}

package org.example.prices;

import org.example.prices.enums.PriceTable;
import org.example.prices.enums.Provider;
import org.example.prices.enums.Size;

import java.math.BigDecimal;
import java.util.EnumMap;
import java.util.Map;
import java.util.Optional;

public class PriceTableFrance {

    private static final Map<Provider, Map<Size, BigDecimal>> lookup = new EnumMap<>(Provider.class);

    static {
        for (PriceTable entry : PriceTable.values()) {
            lookup.computeIfAbsent(entry.provider(), p -> new EnumMap<>(Size.class))
                    .put(entry.size(), entry.price());
        }
    }

    public static Optional<BigDecimal> getPrice(Provider provider, Size size) {
        return Optional.ofNullable(
                lookup.getOrDefault(provider, Map.of()).get(size)
        );
    }

    public static Optional<BigDecimal> getLowestPriceForSize(Size size) {
        return lookup.values().stream()
                .map(m -> m.get(size))
                .filter(p -> p != null)
                .min(BigDecimal::compareTo);
    }
}

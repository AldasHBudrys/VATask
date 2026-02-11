package org.example.prices.enums;

import java.math.BigDecimal;

public enum PriceTable{
    LP_SMALL(Provider.LP, Size.S, BigDecimal.valueOf(1.50)),
    LP_MEDIUM(Provider.LP, Size.M, BigDecimal.valueOf(4.90)),
    LP_LARGE(Provider.LP, Size.L, BigDecimal.valueOf(6.90)),
    MR_SMALL(Provider.MR, Size.S, BigDecimal.valueOf(2.00)),
    MR_MEDIUM(Provider.MR, Size.M, BigDecimal.valueOf(3.00)),
    MR_LARGE(Provider.MR, Size.L, BigDecimal.valueOf(4.00));

    private final Provider provider;
    private final Size size;
    private final BigDecimal price;

    PriceTable(Provider provider, Size size, BigDecimal price) {
        this.provider = provider;
        this.size = size;
        this.price = price;
    }

    public Provider provider() { return provider; }
    public Size size() { return size; }
    public BigDecimal price() { return price; }
}

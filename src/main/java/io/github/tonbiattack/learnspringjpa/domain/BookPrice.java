package io.github.tonbiattack.learnspringjpa.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

@Embeddable
public class BookPrice {

    @Column(name = "price_amount", nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    protected BookPrice() {
        // JPA専用
    }

    private BookPrice(BigDecimal amount) {
        this.amount = amount;
    }

    public static BookPrice of(BigDecimal amount) {
        if (amount == null) {
            throw new IllegalArgumentException("価格は必須です");
        }
        if (amount.signum() < 0) {
            throw new IllegalArgumentException("価格は0以上でなければなりません");
        }
        return new BookPrice(amount.setScale(2, RoundingMode.HALF_UP));
    }

    public BigDecimal amount() {
        return amount;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookPrice that)) {
            return false;
        }
        return amount.compareTo(that.amount) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount.stripTrailingZeros());
    }
}

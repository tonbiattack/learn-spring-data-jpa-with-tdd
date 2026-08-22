package io.github.tonbiattack.learnspringjpa.domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

class BookPriceTest {

    @Test
    void 金額を小数第2位に丸めて保持する() {
        BookPrice price = BookPrice.of(new BigDecimal("1234.567"));

        assertThat(price.amount()).isEqualByComparingTo("1234.57");
    }

    @Test
    void ゼロを許可する() {
        BookPrice price = BookPrice.of(BigDecimal.ZERO);

        assertThat(price.amount()).isEqualByComparingTo("0.00");
    }

    @Test
    void 負の金額を拒否する() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> BookPrice.of(new BigDecimal("-0.01")))
                .withMessage("価格は0以上でなければなりません");
    }

    @Test
    void nullの金額を拒否する() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> BookPrice.of(null))
                .withMessage("価格は必須です");
    }
}

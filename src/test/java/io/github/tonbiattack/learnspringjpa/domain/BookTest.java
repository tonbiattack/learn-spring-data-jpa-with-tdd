package io.github.tonbiattack.learnspringjpa.domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatIllegalStateException;

class BookTest {

    @Test
    void 登録直後の書籍はアーカイブされていない() {
        Book book = Book.register("978-4-0000-0001-1", "TDD with Spring", BookPrice.of(new BigDecimal("3200")));

        assertThat(book.isbn()).isEqualTo("978-4-0000-0001-1");
        assertThat(book.archived()).isFalse();
    }

    @Test
    void 書籍を一度だけアーカイブできる() {
        Book book = Book.register("978-4-0000-0001-1", "TDD with Spring", BookPrice.of(new BigDecimal("3200")));

        book.archive();

        assertThat(book.archived()).isTrue();
        assertThatIllegalStateException().isThrownBy(book::archive)
                .withMessage("すでにアーカイブ済みです");
    }

    @Test
    void 空白だけのタイトルを拒否する() {
        assertThatIllegalArgumentException().isThrownBy(() ->
                Book.register("978-4-0000-0001-1", "  ", BookPrice.of(BigDecimal.ONE)))
                .withMessage("タイトルは必須です");
    }
}

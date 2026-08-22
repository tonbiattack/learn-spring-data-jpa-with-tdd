package io.github.tonbiattack.learnspringjpa.application;

import io.github.tonbiattack.learnspringjpa.domain.Book;
import io.github.tonbiattack.learnspringjpa.domain.BookPrice;
import io.github.tonbiattack.learnspringjpa.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
class CatalogServiceTest {

    @Autowired
    private CatalogService catalogService;

    @Autowired
    private BookRepository bookRepository;

    @BeforeEach
    void clearCatalog() {
        bookRepository.deleteAll();
    }

    @Test
    void 未登録のisbnなら書籍を登録できる() {
        BookSnapshot registered = catalogService.register(
                "978-4-0000-0006-6", "Spring Catalog", new BigDecimal("2800"));

        assertThat(registered.id()).isNotNull();
        assertThat(registered.archived()).isFalse();
        assertThat(bookRepository.findByIsbn("978-4-0000-0006-6")).isPresent();
    }

    @Test
    void 同じisbnの二重登録を拒否する() {
        catalogService.register("978-4-0000-0007-3", "First", new BigDecimal("2100"));

        assertThatThrownBy(() ->
                catalogService.register("978-4-0000-0007-3", "Second", new BigDecimal("2400")))
                .isInstanceOf(DuplicateIsbnException.class);
    }

    @Test
    void 存在しないisbnを含む一括アーカイブは途中の変更もロールバックする() {
        bookRepository.save(Book.register("978-4-0000-0008-0", "Rollback Target", BookPrice.of(new BigDecimal("1900"))));

        assertThatThrownBy(() ->
                catalogService.archiveAll(List.of("978-4-0000-0008-0", "978-4-9999-9999-9")))
                .isInstanceOf(BookNotFoundException.class);

        Book persisted = bookRepository.findByIsbn("978-4-0000-0008-0").orElseThrow();
        assertThat(persisted.archived()).isFalse();
    }
}

package io.github.tonbiattack.learnspringjpa.repository;

import io.github.tonbiattack.learnspringjpa.domain.Book;
import io.github.tonbiattack.learnspringjpa.domain.BookPrice;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Test
    void isbnで書籍を取得できる() {
        bookRepository.save(book("978-4-0000-0002-8", "Persistence Testing", "1800"));

        assertThat(bookRepository.findByIsbn("978-4-0000-0002-8"))
                .isPresent()
                .get()
                .extracting(Book::title)
                .isEqualTo("Persistence Testing");
    }

    @Test
    void アーカイブ済みの書籍を一覧から除外してタイトル順に返す() {
        Book zebra = bookRepository.save(book("978-4-0000-0003-5", "Zebra Book", "2200"));
        bookRepository.save(book("978-4-0000-0004-2", "Alpha Book", "1500"));
        zebra.archive();
        bookRepository.flush();

        assertThat(bookRepository.findByArchivedFalseOrderByTitleAsc())
                .extracting(Book::title)
                .containsExactly("Alpha Book");
    }

    @Test
    void isbnには一意制約がある() {
        bookRepository.saveAndFlush(book("978-4-0000-0005-9", "First", "1000"));

        org.assertj.core.api.Assertions.assertThatThrownBy(() ->
                bookRepository.saveAndFlush(book("978-4-0000-0005-9", "Second", "1000")))
                .isInstanceOf(Exception.class);
    }

    private Book book(String isbn, String title, String price) {
        return Book.register(isbn, title, BookPrice.of(new BigDecimal(price)));
    }
}

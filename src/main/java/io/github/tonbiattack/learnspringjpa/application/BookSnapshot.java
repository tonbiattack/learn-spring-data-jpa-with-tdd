package io.github.tonbiattack.learnspringjpa.application;

import io.github.tonbiattack.learnspringjpa.domain.Book;

import java.math.BigDecimal;

public record BookSnapshot(Long id, String isbn, String title, BigDecimal price, boolean archived) {

    public static BookSnapshot from(Book book) {
        return new BookSnapshot(
                book.id(),
                book.isbn(),
                book.title(),
                book.price().amount(),
                book.archived()
        );
    }
}

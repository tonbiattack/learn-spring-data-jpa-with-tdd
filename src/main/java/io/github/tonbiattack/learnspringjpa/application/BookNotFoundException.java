package io.github.tonbiattack.learnspringjpa.application;

public class BookNotFoundException extends RuntimeException {

    public BookNotFoundException(String isbn) {
        super("ISBN \"%s\" の書籍は見つかりません".formatted(isbn));
    }
}

package io.github.tonbiattack.learnspringjpa.application;

public class DuplicateIsbnException extends RuntimeException {

    public DuplicateIsbnException(String isbn) {
        super("ISBN \"%s\" の書籍はすでに登録されています".formatted(isbn));
    }
}

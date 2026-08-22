package io.github.tonbiattack.learnspringjpa.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

import java.util.Objects;

@Entity
@Table(name = "books", uniqueConstraints = @UniqueConstraint(name = "uk_books_isbn", columnNames = "isbn"))
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, updatable = false, length = 17)
    private String isbn;

    @Column(nullable = false)
    private String title;

    @Embedded
    private BookPrice price;

    @Column(nullable = false)
    private boolean archived;

    protected Book() {
        // JPA専用
    }

    private Book(String isbn, String title, BookPrice price) {
        this.isbn = requireText(isbn, "ISBN");
        this.title = requireText(title, "タイトル");
        this.price = Objects.requireNonNull(price, "価格は必須です");
        this.archived = false;
    }

    public static Book register(String isbn, String title, BookPrice price) {
        return new Book(isbn, title, price);
    }

    public void archive() {
        if (archived) {
            throw new IllegalStateException("すでにアーカイブ済みです");
        }
        archived = true;
    }

    public Long id() {
        return id;
    }

    public String isbn() {
        return isbn;
    }

    public String title() {
        return title;
    }

    public BookPrice price() {
        return price;
    }

    public boolean archived() {
        return archived;
    }

    private static String requireText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + "は必須です");
        }
        return value.trim();
    }
}

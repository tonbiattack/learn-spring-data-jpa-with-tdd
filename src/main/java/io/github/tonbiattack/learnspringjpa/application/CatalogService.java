package io.github.tonbiattack.learnspringjpa.application;

import io.github.tonbiattack.learnspringjpa.domain.Book;
import io.github.tonbiattack.learnspringjpa.domain.BookPrice;
import io.github.tonbiattack.learnspringjpa.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class CatalogService {

    private final BookRepository bookRepository;

    public CatalogService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Transactional
    public BookSnapshot register(String isbn, String title, BigDecimal price) {
        if (bookRepository.findByIsbn(isbn).isPresent()) {
            throw new DuplicateIsbnException(isbn);
        }

        Book book = Book.register(isbn, title, BookPrice.of(price));
        return BookSnapshot.from(bookRepository.save(book));
    }

    public List<BookSnapshot> listActive() {
        return bookRepository.findByArchivedFalseOrderByTitleAsc().stream()
                .map(BookSnapshot::from)
                .toList();
    }

    @Transactional
    public void archiveAll(List<String> isbns) {
        for (String isbn : isbns) {
            Book book = bookRepository.findByIsbn(isbn)
                    .orElseThrow(() -> new BookNotFoundException(isbn));
            book.archive();
        }
    }
}

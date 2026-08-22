package io.github.tonbiattack.learnspringjpa.integration;

import io.github.tonbiattack.learnspringjpa.application.CatalogService;
import io.github.tonbiattack.learnspringjpa.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Dockerが利用可能な環境ではPostgreSQLを起動する。
 * {@code disabledWithoutDocker = true} により、Dockerなしの環境ではこのクラスだけをスキップする。
 */
@SpringBootTest
@Testcontainers(disabledWithoutDocker = true)
class PostgreSQLCatalogIntegrationTest {

    @Container
    @ServiceConnection
    static final PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16-alpine");

    @Autowired
    private CatalogService catalogService;

    @Autowired
    private BookRepository bookRepository;

    @BeforeEach
    void clearCatalog() {
        bookRepository.deleteAll();
    }

    @Test
    void PostgreSQLへ登録した書籍を検索できる() {
        catalogService.register("978-4-0000-0012-7", "PostgreSQL Integration", new BigDecimal("3500"));

        assertThat(bookRepository.findByIsbn("978-4-0000-0012-7"))
                .isPresent();
    }
}

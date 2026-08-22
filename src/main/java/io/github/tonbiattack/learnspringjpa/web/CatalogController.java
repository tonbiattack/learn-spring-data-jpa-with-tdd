package io.github.tonbiattack.learnspringjpa.web;

import io.github.tonbiattack.learnspringjpa.application.BookSnapshot;
import io.github.tonbiattack.learnspringjpa.application.CatalogService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class CatalogController {

    private final CatalogService catalogService;

    public CatalogController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookSnapshot create(@Valid @RequestBody CreateBookRequest request) {
        return catalogService.register(request.isbn(), request.title(), request.price());
    }

    @GetMapping
    public List<BookSnapshot> listActive() {
        return catalogService.listActive();
    }
}

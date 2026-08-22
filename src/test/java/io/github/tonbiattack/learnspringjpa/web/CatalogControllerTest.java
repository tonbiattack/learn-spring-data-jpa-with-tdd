package io.github.tonbiattack.learnspringjpa.web;

import io.github.tonbiattack.learnspringjpa.application.BookSnapshot;
import io.github.tonbiattack.learnspringjpa.application.CatalogService;
import io.github.tonbiattack.learnspringjpa.application.DuplicateIsbnException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CatalogController.class)
class CatalogControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CatalogService catalogService;

    @Test
    void 書籍を作成して201とJSONを返す() throws Exception {
        given(catalogService.register(any(), any(), any())).willReturn(
                new BookSnapshot(1L, "978-4-0000-0009-7", "HTTP with TDD", new BigDecimal("3000.00"), false));

        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"isbn\":\"978-4-0000-0009-7\",\"title\":\"HTTP with TDD\",\"price\":3000}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.isbn").value("978-4-0000-0009-7"))
                .andExpect(jsonPath("$.archived").value(false));
    }

    @Test
    void 重複isbnを409へ写像する() throws Exception {
        given(catalogService.register(any(), any(), any()))
                .willThrow(new DuplicateIsbnException("978-4-0000-0010-3"));

        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"isbn\":\"978-4-0000-0010-3\",\"title\":\"Duplicate\",\"price\":3000}"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.detail").value("ISBN \"978-4-0000-0010-3\" の書籍はすでに登録されています"));
    }

    @Test
    void 不正な入力を400で拒否する() throws Exception {
        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"isbn\":\"\",\"title\":\"\",\"price\":-1}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void アクティブな書籍の一覧を返す() throws Exception {
        given(catalogService.listActive()).willReturn(List.of(
                new BookSnapshot(2L, "978-4-0000-0011-0", "Active Book", new BigDecimal("1800.00"), false)));

        mockMvc.perform(get("/api/books"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Active Book"));
    }
}

# 06 HTTP境界をテストする

## 目的

HTTP層は、JSON入力をユースケースの引数へ変換し、成功結果とエラーをクライアント向けの契約として返す境界です。この章ではデータベースを起動せず、`@WebMvcTest`と`MockMvc`でHTTPの振る舞いだけを確認します。

## 最初のテスト

有効なJSONをPOSTすると`201 Created`と登録済み書籍を返すことをテストします。

```java
mockMvc.perform(post("/api/books")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"isbn\":\"978-4-0000-0009-7\",\"title\":\"HTTP with TDD\",\"price\":3000}"))
    .andExpect(status().isCreated())
    .andExpect(jsonPath("$.isbn").value("978-4-0000-0009-7"));
```

最小実装では、`CatalogController`がリクエストを受け、モック化した`CatalogService`を呼び出します。次に、重複ISBNを`409 Conflict`へ、入力検証の失敗を`400 Bad Request`へ変換するテストを追加します。

| 項目 | 内容 |
|---|---|
| 完成実装 | `src/main/java/.../web/CatalogController.java`、`ApiExceptionHandler.java` |
| 対応テスト | `src/test/java/.../web/CatalogControllerTest.java` |
| 実行 | `./mvnw -Dtest=CatalogControllerTest test` |

## 次に増やす振る舞い

エラー応答に機械可読なエラーコードを追加する場合、`ProblemDetail`の拡張プロパティを固定するテストを先に書きます。例外クラス名をそのままAPI契約に露出させないことが重要です。

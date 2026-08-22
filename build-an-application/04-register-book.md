# 04 登録ユースケースを作る

## 目的

ユースケースは、ドメインオブジェクトと永続化境界を協調させる場所です。この章では、未登録ISBNの書籍を登録し、同じISBNの二重登録を意味のある例外として拒否します。

## 最初のテスト

サービス経由で書籍を登録した結果に識別子が付くことをテストします。

```java
BookSnapshot registered = catalogService.register(
    "978-4-0000-0006-6", "Spring Catalog", new BigDecimal("2800"));

assertThat(registered.id()).isNotNull();
```

最小実装では、`CatalogService`へ`BookRepository`をコンストラクタ注入し、`Book.register`したエンティティを保存します。続いて、先に`findByIsbn`で重複を検出するテストを加え、`DuplicateIsbnException`というアプリケーション語彙を導入します。

| 項目 | 内容 |
|---|---|
| 完成実装 | `src/main/java/.../application/CatalogService.java` |
| 対応テスト | `src/test/java/.../application/CatalogServiceTest.java` |
| 実行 | `./mvnw -Dtest=CatalogServiceTest test` |

## 次に増やす振る舞い

同時リクエストによる二重登録を扱う場合、事前検索だけに依存せず、データベースの一意制約違反をアプリケーション例外へ翻訳するテストを追加してください。

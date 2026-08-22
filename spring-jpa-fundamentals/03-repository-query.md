# 03 Repositoryの問い合わせを育てる

## 目的

Repositoryのメソッド名は単なるJava APIではなく、Spring Data JPAが解析してクエリへ変換する宣言です。この章では、`findByIsbn`と`findByArchivedFalseOrderByTitleAsc`を、実際にJPAとデータベースを起動する`@DataJpaTest`で確認します。

## 最初のテスト

ISBNで保存済み書籍を取得できることをテストします。

```java
bookRepository.save(book("978-4-0000-0002-8", "Persistence Testing", "1800"));

assertThat(bookRepository.findByIsbn("978-4-0000-0002-8"))
    .isPresent();
```

まずは`JpaRepository<Book, Long>`を継承し、`Optional<Book> findByIsbn(String isbn)`を宣言します。次に、アーカイブ済み書籍の除外とタイトル順を別の振る舞いとして追加します。最後に、ISBNの一意制約を`flush()`時に確認し、テストがメモリ上の見かけだけを検証していないことを確かめます。

| 項目 | 内容 |
|---|---|
| 完成実装 | `src/main/java/.../repository/BookRepository.java` |
| 対応テスト | `src/test/java/.../repository/BookRepositoryTest.java` |
| 実行 | `./mvnw -Dtest=BookRepositoryTest test` |

## 次に増やす振る舞い

ページングを加える場合は、データ件数だけでなく並び順が安定することもテストします。部分一致検索へ進む前には、検索語が空の場合の仕様を明示してください。

# 05 一つの作業単位をトランザクションにする

## 目的

複数の書籍をアーカイブするとき、途中で一件でも見つからなければ先行更新を残してはいけません。この章では、`CatalogService.archiveAll`を作業単位とし、メソッドに`@Transactional`を置いてロールバックを振る舞いとしてテストします。

Spring Data JPAのリファレンスでは、複数Repositoryにまたがる非CRUD操作に対し、ファサードまたはサービス層でトランザクション境界を定義する方法が示されています。[1]

## 最初のテスト

存在する書籍の次に存在しないISBNを渡した場合、例外後も最初の書籍がアーカイブされていないことを確認します。

```java
assertThatThrownBy(() ->
    catalogService.archiveAll(List.of(existingIsbn, "missing")))
    .isInstanceOf(BookNotFoundException.class);

assertThat(bookRepository.findByIsbn(existingIsbn).orElseThrow().archived()).isFalse();
```

最小実装はISBN順に書籍を取得して`archive()`するだけです。このテストを赤にした後、`@Transactional`を追加して緑にします。テストが通ったら、例外型とエラーメッセージを読みやすいアプリケーション語彙へ整えます。

| 項目 | 内容 |
|---|---|
| 完成実装 | `src/main/java/.../application/CatalogService.java` |
| 対応テスト | `src/test/java/.../application/CatalogServiceTest.java` |
| 実行 | `./mvnw -Dtest=CatalogServiceTest test` |

## 次に増やす振る舞い

同時更新を扱う場合は、楽観ロック用の`@Version`を加え、競合した更新を拒否するテストを追加してください。ロックは「必要そうだから」ではなく、失われた更新という観測可能な失敗から導入します。

## 参考資料

[1]: https://docs.spring.io/spring-data/jpa/reference/jpa/transactions.html "Spring Data JPA: Transactionality"

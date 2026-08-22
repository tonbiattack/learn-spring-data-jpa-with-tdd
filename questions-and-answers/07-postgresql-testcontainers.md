# 07 PostgreSQLで確かめる

## 目的

H2を使うスライステストは高速で、教材の通常実行に適しています。一方で、実際に採用するDBMSとの接続やDDL差異は別途確認が必要です。この章ではTestcontainersでPostgreSQLを起動し、同じサービス層を通じて書籍を登録・検索します。

Spring BootはTestcontainersのサービス接続情報を自動構成へ渡す仕組みを提供します。[1] この教材では`PostgreSQLContainer`に`@ServiceConnection`を付け、JDBC接続情報をテストコードで手動設定しません。

## 最初のテスト

Dockerが利用可能な環境で、PostgreSQLへ登録した書籍をRepositoryで検索できることをテストします。

```java
catalogService.register("978-4-0000-0012-7", "PostgreSQL Integration", new BigDecimal("3500"));

assertThat(bookRepository.findByIsbn("978-4-0000-0012-7")).isPresent();
```

まず`@Testcontainers`と`PostgreSQLContainer`を追加します。次に`@ServiceConnection`を付け、Spring Bootがコンテナ接続を使うことを確認します。Dockerがない開発環境を壊さないよう、`disabledWithoutDocker = true`を指定しています。このため通常の`./mvnw test`はDockerなしでも実行でき、該当クラスだけがスキップされます。

| 項目 | 内容 |
|---|---|
| 完成実装 | `src/test/java/.../integration/PostgreSQLCatalogIntegrationTest.java` |
| 実行 | `./mvnw -Dtest=PostgreSQLCatalogIntegrationTest test` |
| 前提 | Dockerデーモンが利用可能であること |

## 次に増やす振る舞い

本番DBと同じバージョンのPostgreSQLイメージへ固定し、マイグレーションツールを導入したら空DBからのスキーマ作成も統合テストに含めてください。実DBテストはH2テストの置き換えではなく、DBMS固有差異を補う層です。

## 参考資料

[1]: https://docs.spring.io/spring-boot/reference/testing/testcontainers.html "Spring Boot: Testcontainers"

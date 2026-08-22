# Learn Spring Data JPA with TDD

**Java 21・Spring Boot 3.5・Spring Data JPA** を、完成コードからではなく小さな振る舞いテストから学ぶための実行可能な教材です。各章では、最初に失敗するテストを確認し、必要最小限の実装を加え、テストが通った後で設計を整える **Red → Green → Refactor** を再現します。

> このリポジトリは完成版です。章別ガイドの「最初のテスト」を手掛かりに実装を一時的に隠し、テスト失敗から学習を始めてください。

## ねらい

Spring Data JPAはJPAデータソースへの一貫したRepositoryモデルを提供します。[1] 本教材では、金額の不変条件、エンティティの状態遷移、Repositoryの派生クエリ、サービス層のトランザクション境界、HTTP境界、実DB統合テストを、書籍カタログという一つの題材で段階的に扱います。Spring Data JPAはユースケース単位でトランザクション境界を置くことを推奨しており、本教材でも`CatalogService`をその境界として扱います。[2]

| 項目 | この教材で行うこと |
|---|---|
| 言語・ランタイム | Java 21、Spring Boot 3.5.16、Maven Wrapper |
| テスト | JUnit 5、AssertJ、`@DataJpaTest`、`@SpringBootTest`、`@WebMvcTest` |
| 永続化 | Spring Data JPA、Hibernate、H2（通常テスト） |
| アプリケーション境界 | Repository、サービス、REST API、`ProblemDetail` |
| 発展 | Testcontainers PostgreSQL。Dockerがない環境ではこのテストクラスだけをスキップします。 |

## 前提

Java 21以上が必要です。Spring Boot 3.xは少なくともJava 17を必要とするため、Java 21はその要件を満たします。[3] 通常のテストにDockerは不要です。PostgreSQL統合テストまで実行する場合だけ、Dockerを起動可能にしてください。TestcontainersはJUnitと連携して、テスト用の一時的な実サービスを管理できます。[4]

## はじめ方

```bash
# リポジトリ取得後、全テストを実行する
./mvnw test

# パッケージ作成まで検証する
./mvnw verify

# 任意: Dockerがある環境でPostgreSQL統合テストも確認する
./mvnw -Dtest=PostgreSQLCatalogIntegrationTest test
```

最初の二つのコマンドはH2を使うため、Dockerなしで実行できます。`PostgreSQLCatalogIntegrationTest`は`@ServiceConnection`によりコンテナの接続情報をSpring Bootへ渡します。[4]

## 学び方

各章では、最初に章ガイドの「最初のテスト」を読みます。次に対応する完成実装を削除またはコメントアウトし、失敗することを確認します。そのテストを通す最小のコードだけを書き、緑になってから重複・命名・責務を整えます。最後に「次に増やす振る舞い」を自分でテストとして追加してください。

## 目次

### Spring JPAの基礎

| # | 章 | 主な完成実装 |
|---:|---|---|
| 01 | [価格を値オブジェクトにする](spring-jpa-fundamentals/01-book-price.md) | `domain/BookPrice` |
| 02 | [書籍をエンティティにする](spring-jpa-fundamentals/02-book-entity.md) | `domain/Book` |
| 03 | [Repositoryの問い合わせを育てる](spring-jpa-fundamentals/03-repository-query.md) | `repository/BookRepository` |

### アプリケーションを作る

| # | 章 | 主な完成実装 |
|---:|---|---|
| 04 | [登録ユースケースを作る](build-an-application/04-register-book.md) | `application/CatalogService#register` |
| 05 | [一つの作業単位をトランザクションにする](build-an-application/05-transaction-boundary.md) | `application/CatalogService#archiveAll` |
| 06 | [HTTP境界をテストする](build-an-application/06-http-boundary.md) | `web/CatalogController` |

### 補足と発展

| # | 章 | 主な完成実装 |
|---:|---|---|
| 07 | [PostgreSQLで確かめる](questions-and-answers/07-postgresql-testcontainers.md) | `integration/PostgreSQLCatalogIntegrationTest` |

## コード配置

| パス | 内容 |
|---|---|
| `src/main/java` | 完成実装 |
| `src/test/java` | 振る舞いテスト、JPAスライステスト、統合テスト |
| `spring-jpa-fundamentals/` | 基礎章ガイド |
| `build-an-application/` | アプリケーション章ガイド |
| `questions-and-answers/` | 補足章ガイド |
| `DESIGN.md` | Java/Spring固有の置換判断 |
| `coverage-matrix.md` | 原典との対応範囲 |
| `VERIFICATION.md` | 実行したテスト・ビルド・環境の検証記録 |

## 帰属とライセンス

本教材は[Learn Go with Tests][5]の「小さなテストで概念を学び、段階的にシステムへ進む」という学習方針から着想を得ています。原典の文章・コードを複製せず、JavaとSpring Data JPAの慣用へ独自に再構成しました。原典はMIT Licenseで公開されています。[5] 本リポジトリもMIT Licenseで提供します。

## 参考資料

[1]: https://docs.spring.io/spring-data/jpa/reference/ "Spring Data JPA Reference"
[2]: https://docs.spring.io/spring-data/jpa/reference/jpa/transactions.html "Spring Data JPA: Transactionality"
[3]: https://docs.spring.io/spring-boot/system-requirements.html "Spring Boot: System Requirements"
[4]: https://docs.spring.io/spring-boot/reference/testing/testcontainers.html "Spring Boot: Testcontainers"
[5]: https://quii.gitbook.io/learn-go-with-tests "Learn Go with Tests"

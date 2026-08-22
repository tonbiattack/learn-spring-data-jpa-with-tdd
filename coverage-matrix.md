# Learn Go with Tests 対応表

この表は、[Learn Go with Tests][1]の主題をJava・Spring Data JPA版でどのように再構成したかを示します。**実装済み**と表記するのは、章の説明、完成コード、対応テストがすべてある場合だけです。原典の文章・コードは複製せず、Java/Springの学習課題として書き直しています。

| 原典の主題 | Java・Spring Data JPA版の章 | 主な置換・対応 | 状態 | 根拠 |
|---|---|---|---:|---|
| 値・エラー | 01 価格を値オブジェクトにする | `BookPrice`の不変条件と例外 | ★★★ | ガイド、`BookPrice`、`BookPriceTest` |
| 構造体・メソッド | 02 書籍をエンティティにする | JPAエンティティと状態遷移 | ★★★ | ガイド、`Book`、`BookTest` |
| 配列・探索 | 03 Repositoryの問い合わせを育てる | 派生クエリと`@DataJpaTest` | ★★★ | ガイド、`BookRepository`、`BookRepositoryTest` |
| 依存性注入 | 04 登録ユースケースを作る | コンストラクタ注入とサービス | ★★★ | ガイド、`CatalogService`、`CatalogServiceTest` |
| 状態とエラー | 05 一つの作業単位をトランザクションにする | `@Transactional`とロールバック | ★★★ | ガイド、`archiveAll`、`CatalogServiceTest` |
| HTTP/I/O | 06 HTTP境界をテストする | `MockMvc`と`ProblemDetail` | ★★★ | ガイド、Web層、`CatalogControllerTest` |
| 外部境界 | 07 PostgreSQLで確かめる | Testcontainers PostgreSQL | ★★★ | ガイド、`PostgreSQLCatalogIntegrationTest` |
| 並行性・キャンセル | 未対応 | Springの非同期実行・ロック戦略は別教材で扱う | ☆☆☆ | 実装・テストなし |
| リフレクション・ジェネリクス | 未対応 | JPAのメタモデル・動的クエリは対象外 | ☆☆☆ | 実装・テストなし |

## 評価基準

| 評価 | 条件 |
|---|---|
| ★★★ 実装済み | 章の説明、完成コード、テストがある。 |
| ★★☆ 部分実装 | 近い題材はあるが、原典の論点の一部を省略・再構成している。 |
| ☆☆☆ 未着手 | 章または完成実装・テストがない。 |

## 言語固有の置換判断

Goの構造体、インターフェース、組み込みテスト機構をJavaへ機械的に変換していません。代わりに、JPAのエンティティと埋め込み可能な値オブジェクト、Spring DataのRepository、Springのトランザクション、MockMvcを採用しました。Spring Data JPAはJPAデータソース向けのRepository支援を提供します。[2] また、複数更新を含む作業単位の境界はサービス層に置くことを採用しています。[3]

## 集計

| 評価 | 件数 |
|---|---:|
| ★★★ 実装済み | 7 |
| ★★☆ 部分実装 | 0 |
| ☆☆☆ 未着手 | 2 |

## 参考資料

[1]: https://quii.gitbook.io/learn-go-with-tests "Learn Go with Tests"
[2]: https://docs.spring.io/spring-data/jpa/reference/ "Spring Data JPA Reference"
[3]: https://docs.spring.io/spring-data/jpa/reference/jpa/transactions.html "Spring Data JPA: Transactionality"

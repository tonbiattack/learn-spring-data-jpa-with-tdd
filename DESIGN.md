# 設計方針

この教材では、特定言語のAPIや構文を写経するのではなく、**小さなテストから設計上の判断を積み上げる**というTDDの進め方をJavaとSpring Data JPAの慣用へ置き換えます。すべての章で、説明、完成実装、対応テストを一組として扱います。

## 置換の原則

| 原典で扱う主題 | Java・Spring Data JPA版での表現 | 選定理由 |
|---|---|---|
| 基本値とエラー | `BookPrice`、`IllegalArgumentException` | 金額の不変条件を永続化前に閉じ込める。 |
| 構造体とメソッド | JPAエンティティ`Book`と振る舞い`archive()` | 識別子を持つ状態と値オブジェクトを分離する。 |
| コレクションと探索 | `JpaRepository`の派生クエリ | Javaのコレクション操作ではなく、永続化境界の問い合わせをテストする。 |
| 依存性注入とモック | コンストラクタ注入、`@WebMvcTest`の`@MockBean` | HTTP層をサービス層から隔離して検証する。 |
| アプリケーションの副作用 | `CatalogService`上の`@Transactional` | 複数エンティティ変更を一つの作業単位として扱う。 |
| HTTP/I/O | `MockMvc`、`ProblemDetail` | 実際のHTTP入出力形式をネットワークなしで検証する。 |
| 外部サービスとの統合 | Testcontainers PostgreSQL | 開発DBとの方言や接続差異を補助的に確認する。 |

## テストの層を分ける理由

`BookPriceTest`と`BookTest`はSpringコンテナを起動しない純粋な単体テストです。`BookRepositoryTest`は`@DataJpaTest`でJPAコンポーネントに範囲を絞り、派生クエリと一意制約を確認します。`CatalogServiceTest`は完全なSpringコンテキストでサービスのトランザクション境界を検証し、`CatalogControllerTest`は`@WebMvcTest`でHTTP契約だけを検証します。

Spring Data JPAでは、リポジトリの既定メソッドにトランザクション設定がある一方、複数リポジトリにまたがる作業単位はサービス層のようなファサードに境界を置く方法が示されています。[1] そのため、`archiveAll`をサービス層に置き、途中で書籍が見つからない場合に先行更新が残らないことを統合テストで確認します。

## 実DBテストの扱い

通常テストはH2を使い、教材の開始障壁を下げます。ただし、組み込みDBだけでは本番候補DBとの接続やDDLの差異を確認しきれません。第07章ではTestcontainersのPostgreSQLを使います。Spring Bootはサービス接続情報を自動構成へ渡す仕組みを提供するため、`@ServiceConnection`を使用します。[2] Dockerがない環境では、第07章のテストクラスだけをスキップし、他の教材テストは実行可能なままにします。

## 参照

[1]: https://docs.spring.io/spring-data/jpa/reference/jpa/transactions.html "Spring Data JPA: Transactionality"
[2]: https://docs.spring.io/spring-boot/reference/testing/testcontainers.html "Spring Boot: Testcontainers"

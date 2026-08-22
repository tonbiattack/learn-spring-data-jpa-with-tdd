# 検証記録

この記録は、公開前に実行したビルドとテストの結果です。通常テストはH2を使うためDockerを必要としません。PostgreSQL統合テストはDockerが見つからない環境では意図的にスキップされます。

| 実行日 | コマンド | 結果 |
|---|---|---|
| 2026-08-22 | `./mvnw -B test` | **成功**。18テスト実行、失敗0、エラー0、Docker未利用のPostgreSQL統合テスト1件をスキップ。 |
| 2026-08-22 | `./mvnw -B verify` | **成功**。テスト、JARパッケージ作成、Spring Boot再パッケージ化を完了。 |
| 2026-08-22 | `git diff --check` | **成功**。空白エラーなし。 |

## 実行環境

| 項目 | 値 |
|---|---|
| Java | OpenJDK 21.0.11 |
| Maven Wrapper | 3.9.11 |
| Spring Boot | 3.5.16 |
| Docker | 未導入。第07章のTestcontainersテストはスキップ。 |

Dockerを起動できる環境では、次のコマンドでPostgreSQL統合テストを単独実行できます。

```bash
./mvnw -Dtest=PostgreSQLCatalogIntegrationTest test
```

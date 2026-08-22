# 01 価格を値オブジェクトにする

## 目的

永続化やHTTPに進む前に、価格という小さな値の不変条件をテストで固定します。`BigDecimal`をそのままアプリケーション全体へ渡さず、`BookPrice`に「nullではない」「負ではない」「小数第2位へ丸める」という規則を閉じ込めます。

## 最初のテスト

まず、負の金額を拒否するテストを書きます。

```java
assertThatIllegalArgumentException()
    .isThrownBy(() -> BookPrice.of(new BigDecimal("-0.01")))
    .withMessage("価格は0以上でなければなりません");
```

この時点では`BookPrice`が存在しないため、コンパイルも通りません。最小実装として`of`ファクトリメソッドだけを追加し、次にゼロ、null、小数第2位の丸めを一つずつテストで追加します。

| 項目 | 内容 |
|---|---|
| 完成実装 | `src/main/java/.../domain/BookPrice.java` |
| 対応テスト | `src/test/java/.../domain/BookPriceTest.java` |
| 実行 | `./mvnw -Dtest=BookPriceTest test` |

## 次に増やす振る舞い

通貨コードが必要な場合、`Currency`を値として加えたときに異通貨の加算を禁止するテストを検討してください。JPA埋め込み型にそのまま拡張するか、別テーブルへ正規化するかは、通貨が価格固有の値か独立した参照データかによって判断します。

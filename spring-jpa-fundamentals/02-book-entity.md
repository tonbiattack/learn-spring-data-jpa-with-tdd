# 02 書籍をエンティティにする

## 目的

値オブジェクトとは異なり、書籍は登録後も同じISBNを持ちながら状態を変えます。この章では、JPAエンティティを単なるデータ入れ物にせず、アーカイブという状態遷移を自身のメソッドに置きます。

## 最初のテスト

登録直後の書籍がアーカイブされていないことをテストします。

```java
Book book = Book.register("978-4-0000-0001-1", "TDD with Spring", BookPrice.of(new BigDecimal("3200")));

assertThat(book.archived()).isFalse();
```

このテストを通す最小実装は、ISBN、タイトル、価格、`archived=false`を持つ`Book.register`です。次に`archive()`を追加し、二回目のアーカイブを例外にするテストを足します。JPA用の引数なしコンストラクタは技術的な要請ですが、学習者が使う公開生成経路にはしません。

| 項目 | 内容 |
|---|---|
| 完成実装 | `src/main/java/.../domain/Book.java` |
| 対応テスト | `src/test/java/.../domain/BookTest.java` |
| 実行 | `./mvnw -Dtest=BookTest test` |

## 次に増やす振る舞い

タイトル変更を加える場合、アーカイブ済み書籍では変更を拒否するか、履歴として保存するかを先にテストで決めてください。仕様が曖昧なままsetterを増やすことは避けます。

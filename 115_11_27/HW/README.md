# 會員覆寫獨立範例

初稿由 Codex 生成。先填學生講義 B1 預測，再執行；這三檔為完整觀察範例，不是探測車答案。

把 `Member.java`、`VipMember.java`、`MemberDemo.java` 放自己的 `java-08/src`。在 `java-08` 執行：

```powershell
javac -encoding UTF-8 -d out src/*.java
java -cp out MemberDemo
```

三檔已構成多檔合作；以 VS Code 檢查位置，再用 IntelliJ IDEA 開同一 `java-08`，確認已安裝 SDK、`src` 來源根與 `MemberDemo` 入口。不建 Maven／Gradle，不要求每個活動雙 IDE 重做。

## 1. 實際執行結果與預測比對（講義 B1）

```text
Member 建構子: Amy
Member 建構子: Bob
VipMember 建構子: Bob
會員 Amy / 點數=12
VIP 會員 Bob / 點數=28 / 獎勵次數=1
VIP 會員 Bob / 點數=28 / 獎勵次數=1
```

## 2. 觀察與比對結果（與預期相符）

* **建構子呼叫順序**：建立 `VipMember("Bob")` 時，會先觸發父類別 `Member` 的建構子，再執行子類別 `VipMember` 自己的建構子。
* **多型與動態綁定**：`Member memberView = bob;` 讓父類別型態的參考變數 `memberView` 指向同一個 `VipMember` 物件（未建立新物件）。呼叫 `memberView.describe()` 時，實際執行的是子類別 `VipMember` 覆寫（`@Override`）後的版本，因此輸出與 `bob.describe()` 完全相同。
* **編譯期型態檢查**：若呼叫 `memberView.claimBonus()` 會發生編譯錯誤，因為編譯器只看變數宣告型態（`Member`），而 `Member` 類別中並沒有定義 `claimBonus()` 方法。
* **`super.describe()` 機制**：在子類別方法中透過 `super.describe()` 指定呼叫父類別版本的實作來組合字串，同樣是在同一個物件上運作，不會產生第二個物件。

## 3. 完整預期輸出核對區

先預測，才閱讀下列核對區。

<details>
<summary>完成預測後展開</summary>v

```text
Member 建構子: Amy
Member 建構子: Bob
VipMember 建構子: Bob
會員 Amy / 點數=12
VIP 會員 Bob / 點數=28 / 獎勵次數=1
VIP 會員 Bob / 點數=28 / 獎勵次數=1
```

</details>

## 4. 補充說明

* `memberView` 與 `bob` 指向同一物件；`Member` 型態參考可呼叫 `describe`，實際執行 `VipMember` 的覆寫。`memberView.claimBonus()` 則無法編譯，因為 `Member` 沒有宣告該方法。
* B3 的小修改由學生在 `experiments` 副本實作，不直接修改後跑程式而略過預測。
* `super.describe()` 是延伸閱讀：在子類別方法中指定呼叫父類別版本，不代表建立第二個物件。範例不處理 `null`、負價格以外的完整輸入防護、轉型或例外。
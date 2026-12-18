# 酒吧點單結帳系統（物件導向程式設計 期末專題｜最終版 v2.3）

外場人員可以查看酒單、登記客人入座、點單、結帳（自動算會員折扣與低消）、查詢各桌狀況，並留下本次營業紀錄。規格寫在 [`spec.md`](spec.md)。

最終版提供 Swing 圖形介面與主控台鍵盤操作版。`Main` 啟動圖形介面；`BarApp` 保留鍵盤選單操作。v2.1 把品項種類「水煙」改為「餐點」；v2.2 新增鍵盤操作；v2.3 整合圖形介面並更新類別圖。


## 檔案

```text
spec.md                 規格 v2.3：約定、規則 R1～R9、6 個故事、17 條自動 AC + 5 條人工 AC、酒單、設計
AI_USAGE.md             AI 使用紀錄（第一版、第二版、整合三段）
指令.txt                 在 src 裡編譯、執行的指令
驗收輸入.txt             US-6 人工驗收用的一組鍵盤輸入
報告手冊.md              報告前必讀：執行、故事、程式、類別圖、每個檔案的講解
diagrams/
  class_diagram.puml    類別圖原始檔（PlantUML）
  class_diagram.svg     類別圖
src/                    16 個 Java 檔
  Main.java             圖形介面進入點
  BarFrame.java         Swing 桌況、酒單與營業紀錄介面
  BarApp.java           現場操作程式（鍵盤選單，US-6）
  AcceptanceCheck.java  驗收程式：每條 AC 一個方法
  MenuData.java         16 項酒單（BarFrame、BarApp 與 AcceptanceCheck 共用）
講解筆記/
  A_US-1_開桌與點單.md    （含 US-4 查看酒單）
  B_US-2_結帳.md
  C_US-3_查詢與設計.md    （含 US-5 營業紀錄）
```

## 執行（照第一版的方式，在 src 裡）

```powershell
cd <你的路徑>\final\src
javac -encoding UTF-8 *.java
java AcceptanceCheck
java Main
java BarApp
```

`java Main` 會啟動 Swing 圖形介面。
`java BarApp` 是鍵盤操作版：照選單輸入數字，自己開桌、點單、結帳，輸入 `0` 結束。

`AcceptanceCheck` 最後一行應為 `=== 通過 17 / 17 條 ===`。中文變成亂碼時，先執行 `chcp 65001` 再重跑。
在 `src` 裡編譯會產生 `.class` 檔，已寫進 `.gitignore`，**不要 commit**。

## 用 IntelliJ IDEA 建立專案（老師規定）

1. IntelliJ → **New Project** → Java。Name 填 `final`（或組名），Build system 選 **IntelliJ**，**取消勾選** Add sample code → Create
2. 把這份資料夾 `src/` 裡的 16 個 `.java` 檔複製到 IntelliJ 專案的 `src/`
3. 把 `spec.md`、`AI_USAGE.md`、`README.md`、`指令.txt`、`diagrams/`、 複製到專案根目錄（和 `src/` 同一層）
4. 用這份資料夾的 `.gitignore` 蓋掉 IntelliJ 產生的那份
5. 打開 `AcceptanceCheck.java`，按 `main` 旁的綠色箭頭執行，確認 `通過 17 / 17 條`；再執行 `Main`
6. 用 GitHub Desktop commit、push，把 repo 網址填進老師的表單

## 分工

| 成員 | 負責故事 | 主要程式 |
|---|---|---|
| A114222072 嚴心妤 | US-1 開桌與點單、US-4 查看酒單 | `BarSystem.openTable`／`order`／`menuReport`、`Table`、`OrderLine`、`MenuItem`、`MenuData` |
| A114222022 陳奕璇 | US-2 結帳、US-6 現場操作 | `BarSystem.checkout`、`MenuItem.chargeFor`、`Food.chargeFor`、`Customer.getPricePercent`、`BarApp` |
| A112223020 洪珩毅 | US-3 查詢、US-5 營業紀錄、類別圖 | `BarSystem.tableReport`／`printTables`（過載）、`recordReport`／`clearRecords`、`diagrams/` |
ˇ

## commit 前一定要做

1. `javac -encoding UTF-8 *.java`（在 `src` 裡）
2. `java AcceptanceCheck`
3. 看到 `通過 17 / 17 條` 才 commit

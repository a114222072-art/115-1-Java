# 第八週AI使用與驗證紀錄

學生姓名／學號：嚴心妤      A114222072。一次主要活動填一列即可；沒有真實AI也能用課堂模擬完成。不要上傳帳密、個資或未授權內容。

| 使用目的與來源 | Prompt／建議摘要 | 採納或拒絕及理由 | 人工驗證方式與結果 | 最終修改 |
|---|---|---|---|---|
| 課堂 Code Review，教師設計的模擬 AI | 詢問如何讓重型車探索得 3 份；模擬 AI 建議在子類別新增同名 `private explore()` 方法 | 拒絕此做法；父類別 `private` 方法不被子類別覆寫（不具動態綁定），`execute(1)` 仍走父類別原本流程 | 先預測可編譯但產量仍為 2；執行 `HeavyRoverTry` 時「探索後」與「完成後狀態維持」顯示「不符」；加 `@Override` 編譯失敗；修正後重跑所有項目皆顯示「相符」 | 移除無效 `private` 方法，改覆寫 `protected int exploreYield()` 回傳 `3`，保留 `drill` 與 `execute` |
| 程式實作與除錯，真實 AI（Gemini，2026/12/02） | 請 AI 協助釐清 `115_11_27` 專案目錄與編譯路徑，並完成 `Rover`、`HeavyRover` 覆寫（`exploreYield` 與 `execute`）及 `CompareMissions` 多型呼叫（`TODO 1`～`TODO 4`） | 部分採納並自行核對；採納終端機編譯路徑修正、`@Override` 覆寫結構與 `Rover` 型態多型宣告；檔案複製、存檔位置及最終執行驗證均由本人親自比對 `starter` 與 `HW` 目錄確認，不直接盲信 AI 輸出 | 在終端機執行 `javac -encoding UTF-8 -d out src\*.java` 編譯，並依序執行 `MemberDemo`、`DrillMissionTry` 與 `CompareMissions` 驗證；確認 `DrillMissionTry` 全部顯示「相符」，且 `CompareMissions` 中一般車與重型車在相同腳本下呈現預期產量差異 | 完成 `Rover.java`（`TODO 1`）、`HeavyRover.java`（`TODO 2`、`TODO 4`）與 `CompareMissions.java`（`TODO 3`） |
![](https://picgocloud.com/m/kabfgag0/6ad54732-ebff-45a1-a249-e81334be6178.png)
![](https://picgocloud.com/m/kabfgag0/62fbcd77-fb25-4482-bada-7882564c742a.png)
![](https://picgocloud.com/m/kabfgag0/e720c85c-512a-4afe-a6dd-3ce8f123ff58.png)

## 虛構填寫示範（學生本人紀錄，非真實AI對話）

| 使用目的與來源 | Prompt／建議摘要 | 採納或拒絕及理由 | 人工驗證方式與結果 | 最終修改 |
|---|---|---|---|---|
| 課堂Code Review，教師設計的模擬AI | 讓重型車探索得3份；建議在子類別新增同名private explore | 拒絕此做法；父類別private方法不被覆寫，execute仍走父類別流程 | 先預測可編譯但不改產量；HeavyRoverTry的「探索後」與「完成後狀態維持」顯示「不符」；加@Override編譯失敗；修正後同入口十五行都顯示「相符」 | 移除無效private方法，改覆寫protected int exploreYield()，保留drill與execute |

本人E1預測：在子類別 `HeavyRover` 宣告同名 `private String explore()` 可以通過編譯，但因 `private` 方法不參與多型覆寫，父類別 `execute(1)` 仍會呼叫 `Rover` 自己的 `explore()`，探索產量依然是 2 份而非 3 份；若在該方法上加 `@Override`，編譯器會直接報錯（method does not override or implement a method from a supertype）。
修正前commit／證據：修正前在 `HeavyRover` 使用 `private explore()`（或誤用第 7 週舊版檔案）時，執行 `HeavyRoverTry` 與 `DrillMissionTry` 測試顯示「探索後」與「指令 4 結果」皆為「不符」（若有加上實際 Git commit 編號可補在此處）。
修正後commit／相同案例重測：在 `HeavyRover` 改為 `@Override protected int exploreYield() { return 3; }` 並覆寫 `execute(int command)` 支援指令 4 後，重新編譯並執行 `HeavyRoverTry`、`DrillMissionTry` 與 `CompareMissions`，所有驗證項目皆顯示「相符」且多型產量與預期一致（若有加上實際 Git commit 編號可補在此處）。
三至五句補強Prompt：我正在撰寫 Java 繼承與多型作業，`Rover` 父類別中已有 `private String explore()` 方法負責執行探索流程，並透過 `protected int exploreYield()` 取得產量（預設回傳 2）。請不要在子類別 `HeavyRover` 中新增同名 `private` 方法，因為 `private` 方法無法被覆寫。請幫我用 `@Override` 正確覆寫 `exploreYield()` 讓重型車探索產量固定回傳 3，並確認子類別不會破壞父類別原有的扣能源與計次邏輯。

若另用真實AI，新增一列，記工具及日期，分開說明哪些建議採納、哪些由本人修改。AI宣稱通過不算人工驗證。

// 類別：CompareMissions（任務比較入口）
// 意義：比較一般探測車與重型探測車執行同一份任務的程式入口。
// 作用：兩台車都用 Rover 型態的變數操作、各自配一個新任務，執行後用 show 印出報表。
// 執行：在本人的 java-09 編譯 src/*.java，再執行 CompareMissions。
// 固定腳本，不讀命令列參數。每個新任務配新車，只run一次。
public class CompareMissions {
    // main：程式進入點。準備固定腳本 {1, 1, 2}，讓兩台新車各執行一次任務並印出報表。
    public static void main(String[] args) {
        int[] script = {1, 1, 2};
        // 兩台車各有一份任務，Mission 一律用 Rover 型態操作。
        Rover normal = new StandardRover(20, 0);
        Mission normalMission = new Mission(normal);
        normalMission.run(script);
        show("一般探測車", normal, normalMission, script.length);

        Rover heavy = new HeavyRover(20, 0);
        Mission heavyMission = new Mission(heavy);
        heavyMission.run(script);
        show("重型探測車", heavy, heavyMission, script.length);
    }

    // show：印出一台車的完整報表：標題、任務回放、指令次數、摘要、最終狀態與電量百分比。
    // 已提供；這裡不判斷車種，也不執行行動，只讀取資料。
    static void show(String label, Rover rover, Mission mission, int scriptLength) {
        System.out.println("=== " + label + " ===");
        MissionLog.printReplay(mission);
        System.out.println("指令次數[0..3]="
                + java.util.Arrays.toString(mission.countCommands()));
        MissionLog.printSummary(scriptLength, mission);
        System.out.println("最終能源=" + rover.getEnergy()
                + ", 樣本數=" + rover.getSamples()
                + ", 行動次數=" + rover.getActionCount()
                + " -> " + mission.getOutcome());
        System.out.println("電量百分比=" + rover.getEnergy() / 20.0 * 100);
    }
}// 類別：CompareMissions（任務比較入口）
// 意義：比較一般探測車與重型探測車執行同一份任務的程式入口。
// 作用：兩台車都用 Rover 型態的變數操作、各自配一個新任務，執行後用 show 印出報表。
// 執行：在本人的 java-09 編譯 src/*.java，再執行 CompareMissions。
// 固定腳本，不讀命令列參數。每個新任務配新車，只run一次。
public class CompareMissions {
    // main：程式進入點。準備固定腳本 {1, 1, 2}，讓兩台新車各執行一次任務並印出報表。
    public static void main(String[] args) {
        int[] script = {1, 1, 2};
        // 兩台車各有一份任務，Mission 一律用 Rover 型態操作。
        Rover normal = new StandardRover(20, 0);
        Mission normalMission = new Mission(normal);
        normalMission.run(script);
        show("一般探測車", normal, normalMission, script.length);

        Rover heavy = new HeavyRover(20, 0);
        Mission heavyMission = new Mission(heavy);
        heavyMission.run(script);
        show("重型探測車", heavy, heavyMission, script.length);
    }

    // show：印出一台車的完整報表：標題、任務回放、指令次數、摘要、最終狀態與電量百分比。
    // 已提供；這裡不判斷車種，也不執行行動，只讀取資料。
    static void show(String label, Rover rover, Mission mission, int scriptLength) {
        System.out.println("=== " + label + " ===");
        MissionLog.printReplay(mission);
        System.out.println("指令次數[0..3]="
                + java.util.Arrays.toString(mission.countCommands()));
        MissionLog.printSummary(scriptLength, mission);
        System.out.println("最終能源=" + rover.getEnergy()
                + ", 樣本數=" + rover.getSamples()
                + ", 行動次數=" + rover.getActionCount()
                + " -> " + mission.getOutcome());
        System.out.println("電量百分比=" + rover.getEnergy() / 20.0 * 100);
    }
}// 類別：CompareMissions（任務比較入口）
// 意義：比較一般探測車與重型探測車執行同一份任務的程式入口。
// 作用：兩台車都用 Rover 型態的變數操作、各自配一個新任務，執行後用 show 印出報表。
// 執行：在本人的 java-09 編譯 src/*.java，再執行 CompareMissions。
// 固定腳本，不讀命令列參數。每個新任務配新車，只run一次。
public class CompareMissions {
    // main：程式進入點。準備固定腳本 {1, 1, 2}，讓兩台新車各執行一次任務並印出報表。
    public static void main(String[] args) {
        int[] script = {1, 1, 2};
        // 兩台車各有一份任務，Mission 一律用 Rover 型態操作。
        Rover normal = new StandardRover(20, 0);
        Mission normalMission = new Mission(normal);
        normalMission.run(script);
        show("一般探測車", normal, normalMission, script.length);

        Rover heavy = new HeavyRover(20, 0);
        Mission heavyMission = new Mission(heavy);
        heavyMission.run(script);
        show("重型探測車", heavy, heavyMission, script.length);
    }

    // show：印出一台車的完整報表：標題、任務回放、指令次數、摘要、最終狀態與電量百分比。
    // 已提供；這裡不判斷車種，也不執行行動，只讀取資料。
    static void show(String label, Rover rover, Mission mission, int scriptLength) {
        System.out.println("=== " + label + " ===");
        MissionLog.printReplay(mission);
        System.out.println("指令次數[0..3]="
                + java.util.Arrays.toString(mission.countCommands()));
        MissionLog.printSummary(scriptLength, mission);
        System.out.println("最終能源=" + rover.getEnergy()
                + ", 樣本數=" + rover.getSamples()
                + ", 行動次數=" + rover.getActionCount()
                + " -> " + mission.getOutcome());
        System.out.println("電量百分比=" + rover.getEnergy() / 20.0 * 100);
    }
}// 類別：CompareMissions（任務比較入口）
// 意義：比較一般探測車與重型探測車執行同一份任務的程式入口。
// 作用：兩台車都用 Rover 型態的變數操作、各自配一個新任務，執行後用 show 印出報表。
// 執行：在本人的 java-09 編譯 src/*.java，再執行 CompareMissions。
// 固定腳本，不讀命令列參數。每個新任務配新車，只run一次。
public class CompareMissions {
    // main：程式進入點。準備固定腳本 {1, 1, 2}，讓兩台新車各執行一次任務並印出報表。
    public static void main(String[] args) {
        int[] script = {1, 1, 2};
        // 兩台車各有一份任務，Mission 一律用 Rover 型態操作。
        Rover normal = new StandardRover(20, 0);
        Mission normalMission = new Mission(normal);
        normalMission.run(script);
        show("一般探測車", normal, normalMission, script.length);

        Rover heavy = new HeavyRover(20, 0);
        Mission heavyMission = new Mission(heavy);
        heavyMission.run(script);
        show("重型探測車", heavy, heavyMission, script.length);
    }

    // show：印出一台車的完整報表：標題、任務回放、指令次數、摘要、最終狀態與電量百分比。
    // 已提供；這裡不判斷車種，也不執行行動，只讀取資料。
    static void show(String label, Rover rover, Mission mission, int scriptLength) {
        System.out.println("=== " + label + " ===");
        MissionLog.printReplay(mission);
        System.out.println("指令次數[0..3]="
                + java.util.Arrays.toString(mission.countCommands()));
        MissionLog.printSummary(scriptLength, mission);
        System.out.println("最終能源=" + rover.getEnergy()
                + ", 樣本數=" + rover.getSamples()
                + ", 行動次數=" + rover.getActionCount()
                + " -> " + mission.getOutcome());
        System.out.println("電量百分比=" + rover.getEnergy() / 20.0 * 100);
    }
}
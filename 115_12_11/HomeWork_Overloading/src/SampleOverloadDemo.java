public class SampleOverloadDemo {
    // main：程式進入點。先讓一台重型車跑完任務，再依序印出六行報表。
    public static void main(String[] args) {
        Rover rover = new HeavyRover(20, 0);                    // 1. Rover 型態的參考變數
        // 先把任務跑完，再用報表讀取同一台車的狀態。
        Mission mission = new Mission(rover);
        mission.run(new int[] {1, 1, 2});

        // TODO 4：建立同一台車的介面參考，依講義 C 的順序寫六個呼叫。
        SampleSource source = rover;                            // 2. 建立指向同一台車的 SampleSource 介面參考
        SampleTray tray = new SampleTray(4);                    // 3. 建立樣本盒物件

        // 以下六行依序比較不同型態與參數選到的 print 版本：
        SampleReport.print("重型車(Rover)", rover);             // 第 1 行：傳入 Rover 參考 -> 選 Rover 詳報版（含能源）
        SampleReport.print("重型車(介面)", source);             // 第 2 行：傳入 SampleSource 參考 -> 選共用報表版（僅樣本數）
        SampleReport.print("樣本盒(物件)", tray);               // 第 3 行：傳入 SampleTray 物件 -> 選共用報表版（僅樣本數）
        SampleReport.print("樣本盒(取樣本數)", tray.getSamples()); // 第 4 行：傳入 int 數字 -> 選 int 版
        SampleReport.print("手動輸入數量", 5);                  // 第 5 行：直接傳入 int 字面值 -> 選 int 版
        SampleReport.print("重型車(轉型介面)", (SampleSource) rover); // 第 6 行：將 Rover 強制轉型為介面 -> 選共用報表版
    }
}
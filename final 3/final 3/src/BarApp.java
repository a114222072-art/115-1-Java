// 酒吧點單結帳系統
// 對應規格：US-6 現場操作（AC-6.1～6.5）

import java.util.Scanner;

// 類別：BarApp（現場操作程式，鍵盤選單）
// 意義：外場人員在現場用鍵盤操作：看酒單、開桌、點單、結帳、查詢、看紀錄。
// 作用：只負責「讀鍵盤 → 呼叫 BarSystem 原有的方法 → 印出結果」。
//       計價、低消、拒絕規則全部在 BarSystem，這裡一條規則都不重寫，所以 17 條 AC 不受影響。
// 寫法：照第 3 週 RoverMission 的方式，Scanner 讀整數、while 迴圈加 running 旗標顯示選單。
//       選項判斷用 if / else if。
public class BarApp {
    // main：建立系統（T1～T4、16 項酒單），然後一直顯示選單，直到輸入 0。
    public static void main(String[] args) {
        BarSystem system = new BarSystem();
        system.addTable("T1");
        system.addTable("T2");
        system.addTable("T3");
        system.addTable("T4");
        MenuData.addAllTo(system);

        // Scanner：第 3 週教的現成輸入工具。System.in 是鍵盤（標準輸入）。
        Scanner input = new Scanner(System.in);
        boolean running = true;
        System.out.println("=== 酒吧點單結帳系統（現場操作）===");
        while (running) {
            System.out.println();
            System.out.println("1 查看酒單｜2 開桌｜3 點單｜4 結帳｜5 查詢全部｜6 查詢某一桌｜7 營業紀錄｜8 清除紀錄｜0 結束");
            System.out.print("請選擇：");
            int choice = input.nextInt();
            if (choice == 1) {
                system.printMenu();
            } else if (choice == 2) {
                openTable(system, input);
            } else if (choice == 3) {
                order(system, input);
            } else if (choice == 4) {
                System.out.print("桌號（例如 T1）：");
                String tableId = input.next();
                System.out.println(system.checkout(tableId).getMessage());
            } else if (choice == 5) {
                system.printTables();
            } else if (choice == 6) {
                System.out.print("桌號（例如 T1）：");
                String tableId = input.next();
                system.printTables(tableId);
            } else if (choice == 7) {
                system.printRecords();
            } else if (choice == 8) {
                system.clearRecords();
                System.out.println("已清除營業紀錄");
            } else if (choice == 0) {
                // 和 RoverMission 一樣：把旗標設成 false，下一次 while 判斷時就離開迴圈。
                running = false;
                System.out.println("謝謝光臨");
            } else {
                System.out.println("請輸入 0～8");
            }
        }
        input.close();
    }

    // openTable：讀桌號、姓名、身分、人數，檢查範圍後呼叫 system.openTable（AC-6.2）。
    // 範圍不對就印拒絕訊息並 return，回到選單，不改任何資料（輸入契約）。
    private static void openTable(BarSystem system, Scanner input) {
        System.out.print("桌號（例如 T1）：");
        String tableId = input.next();
        System.out.print("客人姓名：");
        String name = input.next();
        System.out.print("身分（1 一般客、2 會員、3 VIP）：");
        int type = input.nextInt();
        System.out.print("人數（1～10）：");
        int people = input.nextInt();
        if (type < 1 || type > 3) {
            System.out.println("拒絕：身分請輸入 1～3");
            return;
        }
        if (people < 1 || people > 10) {
            System.out.println("拒絕：人數要 1～10");
            return;
        }
        Customer customer = createCustomer(name, type);
        System.out.println(system.openTable(customer, people, tableId).getMessage());
    }

    // order：讀桌號、品項代碼、份數，檢查份數範圍後呼叫 system.order（AC-6.3）。
    // 桌號不存在、尚未開桌、查無品項，都由 BarSystem.order 依規則 R6 回報，這裡不重寫。
    private static void order(BarSystem system, Scanner input) {
        System.out.print("桌號（例如 T1）：");
        String tableId = input.next();
        System.out.print("品項代碼（例如 C01）：");
        String code = input.next();
        System.out.print("份數（1～20）：");
        int quantity = input.nextInt();
        if (quantity < 1 || quantity > 20) {
            System.out.println("拒絕：份數要 1～20");
            return;
        }
        System.out.println(system.order(tableId, code, quantity).getMessage());
    }

    // createCustomer：依身分數字建立三種客人之一。
    // 回傳型態是 Customer 介面：不管建立的是哪一種，呼叫端都當成 Customer 使用（多型，第 8、9 週）。
    private static Customer createCustomer(String name, int type) {
        if (type == 2) {
            return new MemberCustomer(name);
        }
        if (type == 3) {
            return new VipCustomer(name);
        }
        return new RegularCustomer(name);
    }
}

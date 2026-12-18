// 酒吧點單結帳系統
// 對應規格：spec.md 的驗收條件（AC）。每個 acXX 方法對應一條 AC。

import java.util.ArrayList;

// 類別：AcceptanceCheck（驗收檢查程式）
// 意義：把 spec.md 的每一條 AC 寫成一段檢查，執行後逐條印出 PASS 或 FAIL，最後印出通過幾條。
// 作用：改了程式之後，不是看 AI 說「我改好了」，而是重新執行這支程式，看全部 AC 是否仍然 PASS。
//       只用 if 與 boolean 判斷，不需要任何測試工具（JUnit 是第 14 週才教）。
//       每條 AC 的「前提／操作／預期」直接對應方法裡的三段程式。
// 注意：每條 AC 都建立一個全新的 BarSystem，讓每條檢查互不影響。
public class AcceptanceCheck {
    // passed、total：記錄目前通過幾條、總共檢查幾條。用 static 是因為整支程式只有一份統計。
    private static int passed = 0;
    private static int total = 0;

    // main：依規格順序執行每一條 AC 的檢查，最後印出總結。
    public static void main(String[] args) {
        System.out.println("=== 酒吧點單結帳系統 驗收檢查（spec v2.1）===");
        ac11();
        ac12();
        ac13();
        ac14();
        ac21();
        ac22();
        ac23();
        ac24();
        ac31();
        ac32();
        ac33();
        ac41();
        ac42();
        ac43();
        ac51();
        ac52();
        ac53();
        System.out.println("=== 通過 " + passed + " / " + total + " 條 ===");
    }

    // check：記錄一條 AC 的結果。condition 為 true 印 PASS，否則印 FAIL。
    private static void check(String acId, String description, boolean condition) {
        total++;
        if (condition) {
            passed++;
            System.out.println("PASS " + acId + " " + description);
        } else {
            System.out.println("FAIL " + acId + " " + description);
        }
    }

    // newSystem：建立驗收用的標準狀態：桌號 T1～T4，酒單是 spec 第 4 節的 16 個品項。
    // 每條 AC 都從同樣的初始狀態開始，結果才可以重現。
    private static BarSystem newSystem() {
        BarSystem system = new BarSystem();
        system.addTable("T1");
        system.addTable("T2");
        system.addTable("T3");
        system.addTable("T4");
        MenuData.addAllTo(system);
        return system;
    }

    // AC-1.1：T1 是空桌，王小明（會員）2 人開 T1 → 成功，T1 變成營業中。
    private static void ac11() {
        BarSystem system = newSystem();                                        // 前提
        BarResult result = system.openTable(new MemberCustomer("王小明"), 2, "T1"); // 操作
        check("AC-1.1", "會員2人開T1成功",                                       // 預期
                result.isSuccess()
                        && result.getMessage().equals("成功：王小明（會員）2人 入座 T1")
                        && system.isOpen("T1"));
    }

    // AC-1.2：王小明在 T1，先點 C01 ×2、再點 F01 ×1 → 小計依序是 700、1300。
    private static void ac12() {
        BarSystem system = newSystem();
        system.openTable(new MemberCustomer("王小明"), 2, "T1");
        BarResult first = system.order("T1", "C01", 2);
        BarResult second = system.order("T1", "F01", 1);
        check("AC-1.2", "點單小計累加為700、1300",
                first.isSuccess()
                        && first.getMessage().equals("成功：T1 點 長島冰茶 ×2，小計 700 元")
                        && second.isSuccess()
                        && second.getMessage().equals("成功：T1 點 炸物拼盤 ×1，小計 1300 元"));
    }

    // AC-1.3：王小明在 T1，李小華再開 T1 → 拒絕，T1 仍是王小明 2 人。
    private static void ac13() {
        BarSystem system = newSystem();
        system.openTable(new MemberCustomer("王小明"), 2, "T1");
        BarResult result = system.openTable(new RegularCustomer("李小華"), 1, "T1");
        check("AC-1.3", "已有客人的桌不能再開",
                !result.isSuccess()
                        && result.getMessage().equals("拒絕：T1 已有客人")
                        && system.getTable("T1").getCustomer().getName().equals("王小明")
                        && system.getTable("T1").getPeople() == 2);
    }

    // AC-1.4：T2 是空桌，點 C01 到 T2 → 拒絕，營業中的桌數仍是 0。
    private static void ac14() {
        BarSystem system = newSystem();
        BarResult result = system.order("T2", "C01", 1);
        check("AC-1.4", "空桌不能點單",
                !result.isSuccess()
                        && result.getMessage().equals("拒絕：T2 尚未開桌")
                        && system.getOpenTableCount() == 0);
    }

    // AC-2.1：會員 2 人在 T1，點 C01 ×2、F01 ×1，結帳 → 調酒 700 打 9 折 630 ＋ 餐點 600 = 1230，T1 變回空桌。
    private static void ac21() {
        BarSystem system = newSystem();
        system.openTable(new MemberCustomer("王小明"), 2, "T1");
        system.order("T1", "C01", 2);
        system.order("T1", "F01", 1);
        BarResult result = system.checkout("T1");
        check("AC-2.1", "會員調酒9折、餐點原價，應付1230，結帳後空桌",
                result.isSuccess()
                        && result.getMessage().equals("成功：T1 結帳，應付 1230 元")
                        && result.getAmount() == 1230
                        && !system.isOpen("T1"));
    }

    // AC-2.2：VIP 1 人在 T3，點 C02 ×2、F01 ×1，結帳 → 調酒 600 打 8 折 480 ＋ 餐點 600 = 1080。
    private static void ac22() {
        BarSystem system = newSystem();
        system.openTable(new VipCustomer("陳先生"), 1, "T3");
        system.order("T3", "C02", 2);
        system.order("T3", "F01", 1);
        BarResult result = system.checkout("T3");
        check("AC-2.2", "VIP調酒8折、餐點不打折，應付1080",
                result.isSuccess()
                        && result.getMessage().equals("成功：T3 結帳，應付 1080 元")
                        && result.getAmount() == 1080);
    }

    // AC-2.3：一般客 3 人在 T2，只點 C02 ×1（300 元），結帳 → 未達低消 3 × 400，應付 1200。
    // 另測：只點 F01 ×2（1200 元），剛好等於低消 → 不算未達，訊息不能有「未達低消」。
    // 另測是為了抓「把 < 寫成 <=」這種邊界錯誤：兩種寫法在第一種情況結果一樣，只有剛好相等時才不同。
    private static void ac23() {
        BarSystem system = newSystem();
        system.openTable(new RegularCustomer("李小華"), 3, "T2");
        system.order("T2", "C02", 1);
        BarResult result = system.checkout("T2");

        BarSystem equalSystem = newSystem();
        equalSystem.openTable(new RegularCustomer("李小華"), 3, "T2");
        equalSystem.order("T2", "F01", 2);
        BarResult equalResult = equalSystem.checkout("T2");

        check("AC-2.3", "未達低消時收人數×400=1200；剛好等於低消不算未達",
                result.isSuccess()
                        && result.getMessage().equals("成功：T2 結帳，未達低消，應付 1200 元")
                        && result.getAmount() == 1200
                        && equalResult.isSuccess()
                        && equalResult.getMessage().equals("成功：T2 結帳，應付 1200 元")
                        && equalResult.getAmount() == 1200);
    }

    // AC-2.4：T4 是空桌，結帳 T4 → 拒絕。
    private static void ac24() {
        BarSystem system = newSystem();
        BarResult result = system.checkout("T4");
        check("AC-2.4", "空桌不能結帳",
                !result.isSuccess()
                        && result.getMessage().equals("拒絕：T4 尚未開桌")
                        && system.getOpenTableCount() == 0);
    }

    // newBusySystem：AC-3.1、AC-3.2 共用的前提：
    // 王小明（會員）2 人開 T1、點 C01 ×2 和 F01 ×1；之後李小華（一般客）3 人開 T2，沒點東西。
    private static BarSystem newBusySystem() {
        BarSystem system = newSystem();
        system.openTable(new MemberCustomer("王小明"), 2, "T1");
        system.order("T1", "C01", 2);
        system.order("T1", "F01", 1);
        system.openTable(new RegularCustomer("李小華"), 3, "T2");
        return system;
    }

    // AC-3.1：查詢全部 → 依開桌先後兩行，格式完全符合規格。
    private static void ac31() {
        BarSystem system = newBusySystem();
        ArrayList<String> lines = system.tableReport();
        check("AC-3.1", "查詢全部兩行、依開桌先後、格式正確",
                lines.size() == 2
                        && lines.get(0).equals("T1｜王小明（會員）2人｜共 3 份｜小計 1300 元")
                        && lines.get(1).equals("T2｜李小華（一般客）3人｜共 0 份｜小計 0 元"));
    }

    // AC-3.2：查詢 T2 → 只列 T2 那一行。
    private static void ac32() {
        BarSystem system = newBusySystem();
        ArrayList<String> lines = system.tableReport("T2");
        check("AC-3.2", "查詢某一桌只列那一桌",
                lines.size() == 1
                        && lines.get(0).equals("T2｜李小華（一般客）3人｜共 0 份｜小計 0 元"));
    }

    // AC-3.3：沒有營業中的桌 → 查詢全部、查詢 T1 都印出規格寫的提示文字。
    private static void ac33() {
        BarSystem system = newSystem();
        ArrayList<String> all = system.tableReport();
        ArrayList<String> one = system.tableReport("T1");
        check("AC-3.3", "沒有營業中的桌時兩種查詢的提示文字正確",
                all.size() == 1
                        && all.get(0).equals("目前沒有營業中的桌")
                        && one.size() == 1
                        && one.get(0).equals("T1 目前是空桌"));
    }

    // AC-4.1：查看酒單 → 16 行、依建立順序；檢查第 1 行（第一個調酒）與第 13 行（第一個餐點）。
    private static void ac41() {
        BarSystem system = newSystem();
        ArrayList<String> lines = system.menuReport();
        check("AC-4.1", "酒單16行，第1行C01、第13行F01格式正確",
                lines.size() == 16
                        && lines.get(0).equals("C01｜調酒｜長島冰茶｜350 元｜伏特加、琴酒、蘭姆酒、龍舌蘭、橙酒與檸檬可樂")
                        && lines.get(12).equals("F01｜餐點｜炸物拼盤｜600 元｜雞塊、薯條、洋蔥圈與甜不辣"));
    }

    // AC-4.2：會員 1 人在 T1 點 C03 ×2（760 元）再結帳 → 新品項一樣打 9 折，應付 684。
    private static void ac42() {
        BarSystem system = newSystem();
        system.openTable(new MemberCustomer("王小明"), 1, "T1");
        BarResult ordered = system.order("T1", "C03", 2);
        BarResult paid = system.checkout("T1");
        check("AC-4.2", "酒單新品項C03可點單、會員9折應付684",
                ordered.isSuccess()
                        && ordered.getMessage().equals("成功：T1 點 經典瑪格麗特 ×2，小計 760 元")
                        && paid.getMessage().equals("成功：T1 結帳，應付 684 元")
                        && paid.getAmount() == 684);
    }

    // AC-4.3：T1 已點 C01 ×2，再點不存在的 C99 → 拒絕，小計仍是 700。
    private static void ac43() {
        BarSystem system = newSystem();
        system.openTable(new MemberCustomer("王小明"), 2, "T1");
        system.order("T1", "C01", 2);
        BarResult result = system.order("T1", "C99", 1);
        check("AC-4.3", "酒單沒有的品項不能點，小計不變",
                !result.isSuccess()
                        && result.getMessage().equals("拒絕：查無品項 C99")
                        && system.getTable("T1").getOriginalSubtotal() == 700);
    }

    // AC-5.1：開桌、點單、結帳各成功一次 → 紀錄 3 行，最新的（結帳）排最前。
    // 會員 2 人只點 C01 ×2：700 打 9 折 630，未達低消 800，所以結帳收 800。
    private static void ac51() {
        BarSystem system = newSystem();
        system.openTable(new MemberCustomer("王小明"), 2, "T1");
        system.order("T1", "C01", 2);
        system.checkout("T1");
        ArrayList<String> lines = system.recordReport();
        check("AC-5.1", "紀錄3行、最新的排最前",
                lines.size() == 3
                        && lines.get(0).equals("成功：T1 結帳，未達低消，應付 800 元")
                        && lines.get(1).equals("成功：T1 點 長島冰茶 ×2，小計 700 元")
                        && lines.get(2).equals("成功：王小明（會員）2人 入座 T1"));
    }

    // AC-5.2：T1 營業中，清除紀錄 → 紀錄顯示「目前尚無營業紀錄」，但 T1 的桌況完全不變。
    private static void ac52() {
        BarSystem system = newSystem();
        system.openTable(new MemberCustomer("王小明"), 2, "T1");
        system.order("T1", "C01", 2);
        system.clearRecords();
        ArrayList<String> lines = system.recordReport();
        ArrayList<String> t1 = system.tableReport("T1");
        check("AC-5.2", "清除紀錄後顯示無紀錄，桌況不變",
                lines.size() == 1
                        && lines.get(0).equals("目前尚無營業紀錄")
                        && system.isOpen("T1")
                        && t1.get(0).equals("T1｜王小明（會員）2人｜共 2 份｜小計 700 元"));
    }

    // AC-5.3：一次成功、三次被拒絕 → 紀錄只有那一次成功。
    private static void ac53() {
        BarSystem system = newSystem();
        system.openTable(new MemberCustomer("王小明"), 2, "T1");
        system.openTable(new RegularCustomer("李小華"), 1, "T1");
        system.order("T2", "C01", 1);
        system.checkout("T4");
        ArrayList<String> lines = system.recordReport();
        check("AC-5.3", "被拒絕的操作不記入紀錄",
                lines.size() == 1
                        && lines.get(0).equals("成功：王小明（會員）2人 入座 T1"));
    }
}

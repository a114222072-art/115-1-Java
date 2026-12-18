// 酒吧點單結帳系統
// 對應規格：US-1 開桌與點單（AC-1.1～1.4）、US-2 結帳（AC-2.1～2.4）、US-3 查詢（AC-3.1～3.3）、
//           US-4 查看酒單（AC-4.1～4.3）、US-5 營業紀錄（AC-5.1～5.3）

import java.util.ArrayList;

// 類別：BarSystem（外場系統）
// 意義：整間店的外場系統，管理「有哪些桌號」「酒單上有什麼」「目前哪幾桌有客人」。
// 作用：提供開桌、點單等功能，並負責檢查規格裡的每一條規則。
//       它只透過 MenuItem 與 Customer 這兩個型態工作，所以新增品項種類或客人身分時，這個類別不必修改。
public class BarSystem {
    // MINIMUM_PER_PERSON：每人低消 400 元（規則 R4）。寫成常數，規則改了只要改這一行。
    private static final int MINIMUM_PER_PERSON = 400;

    // tableIds：店裡所有的桌號，例如 "T1"～"T4"，不論有沒有客人。
    private final ArrayList<String> tableIds = new ArrayList<>();
    // menu：酒單上所有品項。型態是 MenuItem，所以調酒、餐點放在同一個清單裡（多型）。
    private final ArrayList<MenuItem> menu = new ArrayList<>();
    // openTables：目前營業中的桌，依開桌先後排列。結帳後該桌會從這裡移除。
    private final ArrayList<Table> openTables = new ArrayList<>();
    // records：本次營業成功操作的訊息，依發生先後排列（規則 R9）。只存在記憶體，程式結束就消失。
    private final ArrayList<String> records = new ArrayList<>();

    // addTable：登記一個桌號。
    public void addTable(String tableId) {
        tableIds.add(tableId);
    }

    // addMenuItem：把一個品項加進酒單。參數型態是 MenuItem，所以 new Cocktail、new Food 都能傳進來。
    public void addMenuItem(MenuItem item) {
        menu.add(item);
    }

    // getMenuItems：供 Swing 介面依正式酒單建立可點選的品項卡片。
    public ArrayList<MenuItem> getMenuItems() {
        return new ArrayList<MenuItem>(menu);
    }

    // hasTableId：回傳店裡有沒有這個桌號。用 equals 比較字串內容（第 2 週），不能用 ==。
    private boolean hasTableId(String tableId) {
        for (String id : tableIds) {
            if (id.equals(tableId)) {
                return true;
            }
        }
        return false;
    }

    // indexOfOpenTable：找這個桌號在營業中清單裡的位置。
    // 找到回傳索引（0、1、2……）；找不到回傳 -1，代表這桌目前是空桌。
    private int indexOfOpenTable(String tableId) {
        for (int i = 0; i < openTables.size(); i++) {
            if (openTables.get(i).getTableId().equals(tableId)) {
                return i;
            }
        }
        return -1;
    }

    // indexOfMenuItem：用品項編號找它在酒單裡的位置；找不到回傳 -1。
    private int indexOfMenuItem(String code) {
        for (int i = 0; i < menu.size(); i++) {
            if (menu.get(i).getCode().equals(code)) {
                return i;
            }
        }
        return -1;
    }

    // isOpen：回傳這桌現在是否營業中。驗收檢查用它確認開桌、結帳後的狀態。
    public boolean isOpen(String tableId) {
        return indexOfOpenTable(tableId) != -1;
    }

    // getOpenTableCount：回傳目前營業中的桌數。驗收檢查用它確認「被拒絕時資料沒有改變」。
    public int getOpenTableCount() {
        return openTables.size();
    }

    // getTable：回傳營業中的某一桌。呼叫前要先確認 isOpen 為 true。
    public Table getTable(String tableId) {
        return openTables.get(indexOfOpenTable(tableId));
    }

    // openTable：開桌。依規則 R6 的順序檢查，第一個不通過就拒絕並結束：
    //   1. 桌號不存在 → 拒絕
    //   2. 這桌已有客人 → 拒絕（AC-1.3）
    // 全部通過才建立 Table、放進營業中清單（AC-1.1）。被拒絕時不改變任何資料。
    public BarResult openTable(Customer customer, int people, String tableId) {
        if (!hasTableId(tableId)) {
            return new BarResult(false, "拒絕：查無桌號 " + tableId, 0);
        }
        if (isOpen(tableId)) {
            return new BarResult(false, "拒絕：" + tableId + " 已有客人", 0);
        }
        openTables.add(new Table(tableId, customer, people));
        String message = "成功：" + customer.getName() + "（" + customer.getTypeName() + "）"
                + people + "人 入座 " + tableId;
        addRecord(message);
        return new BarResult(true, message, 0);
    }

    // order：點單。依規則 R6 的順序檢查：
    //   1. 桌號不存在 → 拒絕
    //   2. 這桌尚未開桌 → 拒絕（AC-1.4）
    //   3. 品項編號不存在 → 拒絕
    // 全部通過才把點單記到這桌，訊息顯示這桌目前的原價小計（AC-1.2）。
    public BarResult order(String tableId, String itemCode, int quantity) {
        if (!hasTableId(tableId)) {
            return new BarResult(false, "拒絕：查無桌號 " + tableId, 0);
        }
        int tableIndex = indexOfOpenTable(tableId);
        if (tableIndex == -1) {
            return new BarResult(false, "拒絕：" + tableId + " 尚未開桌", 0);
        }
        int itemIndex = indexOfMenuItem(itemCode);
        if (itemIndex == -1) {
            return new BarResult(false, "拒絕：查無品項 " + itemCode, 0);
        }
        Table table = openTables.get(tableIndex);
        MenuItem item = menu.get(itemIndex);
        table.addOrder(item, quantity);
        String message = "成功：" + tableId + " 點 " + item.getName() + " ×" + quantity
                + "，小計 " + table.getOriginalSubtotal() + " 元";
        addRecord(message);
        return new BarResult(true, message, 0);
    }

    // checkout：結帳。依規則 R6 的順序檢查：
    //   1. 桌號不存在 → 拒絕
    //   2. 這桌尚未開桌 → 拒絕（AC-2.4）
    // 通過後：
    //   1. 算出打折後的消費金額（規則 R3，AC-2.1、AC-2.2）
    //   2. 和低消（人數 × 400）比較，未達低消就收低消（規則 R4，AC-2.3）
    //   3. 把這桌從營業中清單移除，該桌變回空桌（規則 R5）
    public BarResult checkout(String tableId) {
        if (!hasTableId(tableId)) {
            return new BarResult(false, "拒絕：查無桌號 " + tableId, 0);
        }
        int tableIndex = indexOfOpenTable(tableId);
        if (tableIndex == -1) {
            return new BarResult(false, "拒絕：" + tableId + " 尚未開桌", 0);
        }
        Table table = openTables.get(tableIndex);
        int total = table.getChargedTotal();
        int minimum = table.getPeople() * MINIMUM_PER_PERSON;
        openTables.remove(tableIndex);
        if (total < minimum) {
            String message = "成功：" + tableId + " 結帳，未達低消，應付 " + minimum + " 元";
            addRecord(message);
            return new BarResult(true, message, minimum);
        }
        String message = "成功：" + tableId + " 結帳，應付 " + total + " 元";
        addRecord(message);
        return new BarResult(true, message, total);
    }

    // tableReport（不帶參數）：查詢全部營業中的桌，一桌一行，依開桌先後排列（AC-3.1）。
    // 沒有任何營業中的桌時，回傳只有一行「目前沒有營業中的桌」（AC-3.3）。
    // 回傳文字清單而不是直接印出，驗收程式才能逐行比對內容。
    public ArrayList<String> tableReport() {
        ArrayList<String> lines = new ArrayList<>();
        for (Table table : openTables) {
            lines.add(formatTable(table));
        }
        if (lines.isEmpty()) {
            lines.add("目前沒有營業中的桌");
        }
        return lines;
    }

    // tableReport（帶 String 參數）：和上一個方法同名，但只查這一桌（AC-3.2）。
    // 兩個方法名稱相同、參數不同，這就是第 10 週學的「過載」：
    // 呼叫時有沒有傳桌號，由編譯器決定執行哪一個版本。
    // 這桌是空桌時回傳「<桌號> 目前是空桌」（AC-3.3）；桌號不存在時回傳「查無桌號 <桌號>」。
    public ArrayList<String> tableReport(String tableId) {
        ArrayList<String> lines = new ArrayList<>();
        if (!hasTableId(tableId)) {
            lines.add("查無桌號 " + tableId);
            return lines;
        }
        int tableIndex = indexOfOpenTable(tableId);
        if (tableIndex == -1) {
            lines.add(tableId + " 目前是空桌");
            return lines;
        }
        lines.add(formatTable(openTables.get(tableIndex)));
        return lines;
    }

    // menuReport：查看酒單，一個品項一行，依加入酒單的順序排列（AC-4.1）。
    // 格式：「C01｜調酒｜長島冰茶｜350 元｜伏特加、……」
    // item.getKindName() 實際是調酒就回傳「調酒」、是餐點就回傳「餐點」，這裡不需要 if 判斷種類（多型）。
    public ArrayList<String> menuReport() {
        ArrayList<String> lines = new ArrayList<>();
        for (MenuItem item : menu) {
            lines.add(item.getCode() + "｜" + item.getKindName() + "｜" + item.getName() + "｜"
                    + item.getPrice() + " 元｜" + item.getDescription());
        }
        return lines;
    }

    // printMenu：把酒單印到螢幕上。
    public void printMenu() {
        printLines(menuReport());
    }

    // addRecord：記一筆營業紀錄。只在開桌、點單、結帳「成功」的那幾行呼叫（規則 R9）。
    // 被拒絕的路徑在更早的 return 就離開方法，走不到這裡，所以不會被記下來（AC-5.3）。
    private void addRecord(String message) {
        records.add(message);
    }

    // recordReport：查看營業紀錄，最新的排最前（AC-5.1）。
    // records 是依發生先後加入的，所以從最後一筆往前讀（i 從 size()-1 遞減到 0）。
    // 沒有紀錄時回傳只有一行「目前尚無營業紀錄」（AC-5.2）。
    public ArrayList<String> recordReport() {
        ArrayList<String> lines = new ArrayList<>();
        for (int i = records.size() - 1; i >= 0; i--) {
            lines.add(records.get(i));
        }
        if (lines.isEmpty()) {
            lines.add("目前尚無營業紀錄");
        }
        return lines;
    }

    // clearRecords：清除營業紀錄。只清 records，不碰 openTables，所以桌況不變（AC-5.2）。
    public void clearRecords() {
        records.clear();
    }

    // printRecords：把營業紀錄印到螢幕上。
    public void printRecords() {
        printLines(recordReport());
    }

    // printTables（不帶參數）：把查詢全部的結果印到螢幕上。
    public void printTables() {
        printLines(tableReport());
    }

    // printTables（帶 String 參數）：把查詢某一桌的結果印到螢幕上。同樣是過載。
    public void printTables(String tableId) {
        printLines(tableReport(tableId));
    }

    // formatTable：把一桌排成規格規定的一行格式。查詢全部與查詢某一桌共用，格式要改時只改這裡。
    // 例：「T1｜王小明（會員）2人｜共 3 份｜小計 1300 元」
    private String formatTable(Table table) {
        Customer customer = table.getCustomer();
        return table.getTableId() + "｜" + customer.getName() + "（" + customer.getTypeName() + "）"
                + table.getPeople() + "人｜共 " + table.getTotalQuantity() + " 份｜小計 "
                + table.getOriginalSubtotal() + " 元";
    }

    // printLines：逐行印出一份文字清單。兩個 printTables 共用。
    private void printLines(ArrayList<String> lines) {
        for (String line : lines) {
            System.out.println(line);
        }
    }
}

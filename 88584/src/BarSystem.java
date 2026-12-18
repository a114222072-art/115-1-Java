/** 系統的三個功能：開桌與點單、結帳、查詢。每個方法回傳要顯示的訊息 */
public class BarSystem {
    private BarTable[] tables;
    private int openCount; // 累計開桌次數

    public BarSystem() {
        tables = new BarTable[4];
        for (int i = 0; i < tables.length; i++) {
            tables[i] = new BarTable("T" + (i + 1));
        }
    }

    /** 依桌號找桌子。輸入契約保證桌號一定存在 */
    private BarTable findTable(String id) {
        for (int i = 0; i < tables.length; i++) {
            if (tables[i].getId().equals(id)) {
                return tables[i];
            }
        }
        return null;
    }

    // ===== US-1 開桌與點單 =====

    public String openTable(String id, Customer customer, int people) {
        BarTable table = findTable(id);
        if (table.isOpen()) {
            return "拒絕：" + id + " 已有客人";
        }
        openCount++;
        table.open(customer, people, openCount);
        return "成功：" + customer.getName() + "（" + customer.getType() + "）"
                + people + "人 入座 " + id;
    }

    public String order(String id, Item item, int quantity) {
        BarTable table = findTable(id);
        if (!table.isOpen()) {
            return "拒絕：" + id + " 尚未開桌";
        }
        table.addOrder(item, quantity);
        return "成功：" + id + " 點 " + item.getName() + " ×" + quantity
                + "，小計 " + table.getSubtotal() + " 元";
    }

    // ===== US-2 結帳 =====

    public String checkout(String id) {
        BarTable table = findTable(id);
        if (!table.isOpen()) {
            return "拒絕：" + id + " 尚未開桌";
        }
        int payable = table.getDiscountedTotal();
        String note = "";
        if (payable < table.getMinimumCharge()) {
            payable = table.getMinimumCharge();
            note = "未達低消，";
        }
        table.clear();
        return "成功：" + id + " 結帳，" + note + "應付 " + payable + " 元";
    }

    // ===== US-3 查詢 =====

    /** 查詢全部，依開桌先後排列 */
    public String queryAll() {
        String result = "";
        for (int order = 1; order <= openCount; order++) {
            for (int i = 0; i < tables.length; i++) {
                if (tables[i].isOpen() && tables[i].getOpenOrder() == order) {
                    if (!result.equals("")) {
                        result = result + "\n";
                    }
                    result = result + tables[i].toLine();
                }
            }
        }
        if (result.equals("")) {
            return "目前沒有營業中的桌";
        }
        return result;
    }

    public String queryTable(String id) {
        BarTable table = findTable(id);
        if (!table.isOpen()) {
            return id + " 目前是空桌";
        }
        return table.toLine();
    }
}

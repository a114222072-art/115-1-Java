// 酒吧點單結帳系統
// 對應規格：R5（一桌一組客人）、AC-1.1～AC-1.3

import java.util.ArrayList;

// 類別：Table（一桌營業中的客人）
// 意義：「哪一桌、坐了誰、幾個人、點了哪些東西」合起來就是一桌營業中的客人。
// 作用：開桌成功時由 BarSystem 建立，放進「營業中清單」；結帳後從清單移除，該桌就變回空桌。
//       所以只要某個桌號不在營業中清單裡，它就是空桌，不需要另外記「空桌」狀態。
public class Table {
    // tableId：桌號，例如 "T1"。
    private final String tableId;
    // customer：這桌的客人。型態是 Customer 介面，所以一般客、會員、VIP 都能放進來。
    private final Customer customer;
    // people：人數，輸入契約保證是 1～10。
    private final int people;
    // orders：這桌點過的每一筆點單，依點單先後排列（第 4 週的 ArrayList）。
    private final ArrayList<OrderLine> orders = new ArrayList<>();

    // 建構子：開桌，記下桌號、客人、人數。剛開桌還沒點東西，所以 orders 是空的。
    public Table(String tableId, Customer customer, int people) {
        this.tableId = tableId;
        this.customer = customer;
        this.people = people;
    }

    // getTableId：回傳桌號。
    public String getTableId() {
        return tableId;
    }

    // getCustomer：回傳這桌的客人。
    public Customer getCustomer() {
        return customer;
    }

    // getPeople：回傳人數。
    public int getPeople() {
        return people;
    }

    // addOrder：新增一筆點單。同一品項點兩次就是兩筆（規則 R8）。
    public void addOrder(MenuItem item, int quantity) {
        orders.add(new OrderLine(item, quantity));
    }

    // getOriginalSubtotal：回傳這桌目前的原價小計 = 每一筆點單原價的加總。
    // 例：長島冰茶 ×2（700）＋炸物拼盤 ×1（600）→ 1300 元（AC-1.2）。
    public int getOriginalSubtotal() {
        int sum = 0;
        for (OrderLine line : orders) {
            sum = sum + line.getOriginalAmount();
        }
        return sum;
    }

    // getTotalQuantity：回傳這桌一共點了幾份 = 每一筆點單份數的加總。
    // 例：長島冰茶 ×2 ＋ 炸物拼盤 ×1 → 共 3 份（AC-3.1）。
    public int getTotalQuantity() {
        int count = 0;
        for (OrderLine line : orders) {
            count = count + line.getQuantity();
        }
        return count;
    }

    // getChargedTotal：回傳這桌打折後的消費金額 = 每一筆點單實際金額的加總（規則 R3）。
    // 例：會員點長島冰茶 ×2（630）＋炸物拼盤 ×1（600）→ 1230 元（AC-2.1）。
    // 這裡還沒有考慮低消；低消由 BarSystem.checkout 處理。
    public int getChargedTotal() {
        int sum = 0;
        for (OrderLine line : orders) {
            sum = sum + line.getChargedAmount(customer);
        }
        return sum;
    }
}

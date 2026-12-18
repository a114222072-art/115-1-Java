// 酒吧點單結帳系統
// 對應規格：R8（同一品項點兩次記兩筆）、AC-1.2（小計 = 單價 × 數量 的加總）

// 類別：OrderLine（一筆點單）
// 意義：「點了哪個品項、幾份」合起來就是一筆點單。
// 作用：點單成功時由 Table 建立並放進該桌的點單清單；結帳時由該桌逐筆加總金額。
public class OrderLine {
    // item：點的品項。型態是 MenuItem，所以調酒、餐點都能放進來。
    private final MenuItem item;
    // quantity：點了幾份，例如 2。輸入契約保證是 1～20。
    private final int quantity;

    // 建構子：建立一筆點單，記下品項與份數。
    public OrderLine(MenuItem item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    // getItem：回傳點的品項。
    public MenuItem getItem() {
        return item;
    }

    // getQuantity：回傳份數。
    public int getQuantity() {
        return quantity;
    }

    // getOriginalAmount：回傳這筆點單的原價金額 = 單價 × 份數。
    // 例：長島冰茶 350 元點 2 份 → 700 元。
    public int getOriginalAmount() {
        return item.getPrice() * quantity;
    }

    // getChargedAmount：回傳這筆點單對這位客人實際要收的金額。
    // 交給品項自己算：item 實際是 Cocktail 就用父類別的打折算法，是 Food 就用它覆寫的原價算法。
    // 這一行不用 if 判斷種類，由執行時的實際物件決定呼叫哪個版本，這就是多型（第 8 週）。
    public int getChargedAmount(Customer customer) {
        return item.chargeFor(quantity, customer);
    }
}

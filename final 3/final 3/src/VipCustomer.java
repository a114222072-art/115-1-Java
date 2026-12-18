// 酒吧點單結帳系統
// 對應規格：R2（VIP 8 折）

// 類別：VipCustomer（VIP，實作 Customer 介面）
// 意義：VIP 身分的客人。
// 作用：保存姓名，並回答「我是 VIP」。
public class VipCustomer implements Customer {
    // name：客人姓名，例如「陳先生」。
    private final String name;

    // 建構子：建立一位 VIP，記下姓名。
    public VipCustomer(String name) {
        this.name = name;
    }

    // getName：回傳姓名。
    @Override
    public String getName() {
        return name;
    }

    // getTypeName：身分名稱固定是「VIP」。
    @Override
    public String getTypeName() {
        return "VIP";
    }

    // getPricePercent：規則 R2 規定 VIP 8 折，也就是付 80%（AC-2.2）。
    @Override
    public int getPricePercent() {
        return 80;
    }
}

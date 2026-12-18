// 酒吧點單結帳系統
// 對應規格：R2（會員 9 折）、AC-1.1（王小明是會員）

// 類別：MemberCustomer（會員，實作 Customer 介面）
// 意義：有會員身分的客人。
// 作用：保存姓名，並回答「我是會員」。
public class MemberCustomer implements Customer {
    // name：客人姓名，例如「王小明」。
    private final String name;

    // 建構子：建立一位會員，記下姓名。
    public MemberCustomer(String name) {
        this.name = name;
    }

    // getName：回傳姓名。
    @Override
    public String getName() {
        return name;
    }

    // getTypeName：身分名稱固定是「會員」。
    @Override
    public String getTypeName() {
        return "會員";
    }

    // getPricePercent：規則 R2 規定會員 9 折，也就是付 90%（AC-2.1）。
    @Override
    public int getPricePercent() {
        return 90;
    }
}

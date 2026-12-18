// 酒吧點單結帳系統
// 對應規格：R2（一般客原價）

// 類別：RegularCustomer（一般客，實作 Customer 介面）
// 意義：沒有會員身分的客人。
// 作用：保存姓名，並回答「我是一般客」。
public class RegularCustomer implements Customer {
    // name：客人姓名，例如「李小華」。
    private final String name;

    // 建構子：建立一位一般客，記下姓名。
    public RegularCustomer(String name) {
        this.name = name;
    }

    // getName：回傳姓名。
    @Override
    public String getName() {
        return name;
    }

    // getTypeName：身分名稱固定是「一般客」。
    @Override
    public String getTypeName() {
        return "一般客";
    }

    // getPricePercent：規則 R2 規定一般客原價，也就是付 100%。
    @Override
    public int getPricePercent() {
        return 100;
    }
}

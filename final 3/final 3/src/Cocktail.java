// 酒吧點單結帳系統
// 對應規格：R1（調酒依身分打折）

// 類別：Cocktail（調酒，MenuItem 的子類別）
// 意義：酒單上的調酒，例如長島冰茶、莫希托。
// 作用：編號、名稱、單價、說明都繼承自 MenuItem，這裡只回答「種類叫什麼」。
public class Cocktail extends MenuItem {
    // 建構子：把編號、名稱、單價、說明交給父類別 MenuItem 的建構子保存。
    public Cocktail(String code, String name, int price, String description) {
        super(code, name, price, description);
    }

    // getKindName：調酒的種類名稱固定是「調酒」。
    @Override
    public String getKindName() {
        return "調酒";
    }
}

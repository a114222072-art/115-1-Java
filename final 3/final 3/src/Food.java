// 酒吧點單結帳系統
// 對應規格：R1（餐點一律原價，不打折）

// 類別：Food（餐點，MenuItem 的子類別）
// 意義：酒單上的餐點，例如炸物拼盤。
// 作用：編號、名稱、單價、說明都繼承自 MenuItem。和調酒不同的地方有兩個：種類名稱，以及「不打折」。
//       所以這個類別覆寫 chargeFor，改變了父類別的計價行為。
public class Food extends MenuItem {
    // 建構子：把編號、名稱、單價、說明交給父類別 MenuItem 的建構子保存。
    public Food(String code, String name, int price, String description) {
        super(code, name, price, description);
    }

    // getKindName：餐點的種類名稱固定是「餐點」。
    @Override
    public String getKindName() {
        return "餐點";
    }

    // chargeFor：覆寫父類別的計價方法。規則 R1 規定餐點一律原價，所以不管客人是什麼身分，
    // 都只算 單價 × 份數，不乘折扣。customer 參數保留不用，是為了和父類別的方法簽名一致，才能覆寫。
    // 例：炸物拼盤 600 元 × 1 份 → VIP 來點也是 600 元（AC-2.2）。
    @Override
    public int chargeFor(int quantity, Customer customer) {
        return getPrice() * quantity;
    }
}

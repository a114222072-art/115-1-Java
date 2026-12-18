// 酒吧點單結帳系統
// 對應規格：R1（品項分調酒、餐點兩種）、AC-1.2（點單小計用原價）、US-4（酒單說明）

// 類別：MenuItem（品項的共同父類別，抽象類別）
// 意義：酒單上每一個品項，例如長島冰茶、炸物拼盤餐點，都有編號、名稱、單價三項資料。
// 作用：把所有品項共同的資料寫在這裡一次。「種類叫什麼」每種品項不同，
//       所以宣告成抽象方法，交給子類別各自回答。BarSystem 只認得 MenuItem，
//       不必知道手上拿的是調酒還是餐點，這就是多型（第 8、9 週）。
// 為什麼是抽象類別：世界上沒有「只是品項、不屬於任何種類」的東西，所以不允許 new MenuItem(...)。
public abstract class MenuItem {
    // code：品項編號，例如 "C01"。建立後不會改變，所以加上 final。
    private final String code;
    // name：品項名稱，例如「長島冰茶」，只用來顯示。
    private final String name;
    // price：單價（元），例如 350。
    private final int price;
    // description：酒材或風味說明，例如「白蘭姆酒、薄荷、萊姆、砂糖與蘇打水」，查看酒單時顯示（US-4）。
    private final String description;

    // 建構子：建立一個品項，記下編號、名稱、單價、說明。
    // 子類別用 super(code, name, price, description) 呼叫它。
    public MenuItem(String code, String name, int price, String description) {
        this.code = code;
        this.name = name;
        this.price = price;
        this.description = description;
    }

    // getCode：回傳品項編號。BarSystem 用它比對外場點的是哪一個品項。
    public String getCode() {
        return code;
    }

    // getName：回傳品項名稱，點單訊息顯示用。
    public String getName() {
        return name;
    }

    // getPrice：回傳單價。
    public int getPrice() {
        return price;
    }

    // getDescription：回傳說明，查看酒單時顯示。
    public String getDescription() {
        return description;
    }

    // getKindName：回傳品項種類的中文名稱，例如「調酒」「餐點」。每個子類別回傳自己的名稱。
    public abstract String getKindName();

    // chargeFor：這個品項點 quantity 份、由 customer 這位客人付錢時，要收多少元。
    // 預設算法（調酒用這個）：單價 × 份數 × 客人的折扣百分比 ÷ 100。
    // int 除以 int 會直接捨去小數（第 2 週整數除法），剛好就是規則 R3 的「無條件捨去」。
    // 先乘再除：若先算 90 / 100 會得到 0，所以一定要把除法放在最後。
    // 例：長島冰茶 350 元 × 2 份 × 90 ÷ 100 = 630 元（AC-2.1）。
    // 餐點不打折，所以 Food 覆寫這個方法（第 8 週覆寫）。
    public int chargeFor(int quantity, Customer customer) {
        return price * quantity * customer.getPricePercent() / 100;
    }
}

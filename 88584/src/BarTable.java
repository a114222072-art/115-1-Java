/** 一張桌子目前的狀況。customer 是 null 代表空桌 */
public class BarTable {
    private static final int MIN_PER_PERSON = 400;

    private String id;
    private Customer customer;
    private int people;
    private int cocktailTotal; // 可打折品項的原價合計
    private int hookahTotal;   // 不打折品項的原價合計
    private int quantityTotal; // 份數
    private int openOrder;     // 第幾個開桌的，查詢時排序用

    public BarTable(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public int getOpenOrder() {
        return openOrder;
    }

    public boolean isOpen() {
        return customer != null;
    }

    public void open(Customer customer, int people, int openOrder) {
        this.customer = customer;
        this.people = people;
        this.openOrder = openOrder;
    }

    public void addOrder(Item item, int quantity) {
        int amount = item.getPrice() * quantity;
        if (item.isDiscountable()) {
            cocktailTotal = cocktailTotal + amount;
        } else {
            hookahTotal = hookahTotal + amount;
        }
        quantityTotal = quantityTotal + quantity;
    }

    /** 原價合計 */
    public int getSubtotal() {
        return cocktailTotal + hookahTotal;
    }

    /** R3：折扣後金額（還沒套低消） */
    public int getDiscountedTotal() {
        return cocktailTotal * customer.getDiscountPercent() / 100 + hookahTotal;
    }

    /** R3：低消金額 */
    public int getMinimumCharge() {
        return people * MIN_PER_PERSON;
    }

    /** R4：結帳後變回空桌 */
    public void clear() {
        customer = null;
        people = 0;
        cocktailTotal = 0;
        hookahTotal = 0;
        quantityTotal = 0;
        openOrder = 0;
    }

    /** 列表的一行 */
    public String toLine() {
        return id + "｜" + customer.getName() + "（" + customer.getType() + "）" + people
                + "人｜共 " + quantityTotal + " 份｜小計 " + getSubtotal() + " 元";
    }
}

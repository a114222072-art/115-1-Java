/** 客人：姓名 + 身分（一般客、會員、VIP） */
public class Customer {
    private String name;
    private String type;

    public Customer(String name, String type) {
        this.name = name;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    /** R2：回傳折數（百分比）。用整數計算，避免小數誤差 */
    public int getDiscountPercent() {
        if (type.equals("VIP")) {
            return 80;
        }
        if (type.equals("會員")) {
            return 90;
        }
        return 100;
    }
}

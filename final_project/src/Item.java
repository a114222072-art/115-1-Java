/** 品項（父類別） */
public abstract class Item {
    private String code;
    private String name;
    private int price;

    public Item(String code, String name, int price) {
        this.code = code;
        this.name = name;
        this.price = price;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    /** R1：這個品項能不能打折，由子類別決定 */
    public abstract boolean isDiscountable();
}

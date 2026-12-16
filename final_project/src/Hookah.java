/** 水煙：一律原價 */
public class Hookah extends Item {
    public Hookah(String code, String name, int price) {
        super(code, name, price);
    }

    @Override
    public boolean isDiscountable() {
        return false;
    }
}

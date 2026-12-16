/** 調酒：依客人身分打折 */
public class Cocktail extends Item {
    public Cocktail(String code, String name, int price) {
        super(code, name, price);
    }

    @Override
    public boolean isDiscountable() {
        return true;
    }
}

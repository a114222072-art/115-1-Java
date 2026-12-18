/** 驗收程式：每條 AC 對應一個方法 */
public class AcceptanceCheck {
    private static Item c01 = new Cocktail("C01", "長島冰茶", 350);
    private static Item c02 = new Cocktail("C02", "莫希托", 300);
    private static Item h01 = new Hookah("H01", "雙蘋果", 600);
    private static Customer wang = new Customer("王小明", "會員");
    private static Customer lee = new Customer("李小華", "一般客");
    private static Customer chen = new Customer("陳先生", "VIP");

    private static int passed = 0;
    private static int total = 0;

    public static void main(String[] args) {
        report("AC-1.1", ac11());
        report("AC-1.2", ac12());
        report("AC-1.3", ac13());
        report("AC-2.1", ac21());
        report("AC-2.2", ac22());
        report("AC-2.3", ac23());
        report("AC-2.4", ac24());
        report("AC-3.1", ac31());
        report("AC-3.2", ac32());
        report("AC-3.3", ac33());
        System.out.println("通過 " + passed + " / " + total + " 條");
    }

    private static void report(String name, boolean ok) {
        total++;
        if (ok) {
            passed++;
            System.out.println(name + " PASS");
        } else {
            System.out.println(name + " FAIL");
        }
    }

    private static boolean ac11() {
        BarSystem bar = new BarSystem();
        String msg = bar.openTable("T1", wang, 2);
        return msg.equals("成功：王小明（會員）2人 入座 T1")
                && bar.queryTable("T1").equals("T1｜王小明（會員）2人｜共 0 份｜小計 0 元");
    }

    private static boolean ac12() {
        BarSystem bar = new BarSystem();
        bar.openTable("T1", wang, 2);
        String first = bar.order("T1", c01, 2);
        String second = bar.order("T1", h01, 1);
        return first.equals("成功：T1 點 長島冰茶 ×2，小計 700 元")
                && second.equals("成功：T1 點 雙蘋果 ×1，小計 1300 元");
    }

    private static boolean ac13() {
        BarSystem bar = new BarSystem();
        bar.openTable("T1", wang, 2);
        String before = bar.queryTable("T1");
        String msg = bar.openTable("T1", lee, 1);
        return msg.equals("拒絕：T1 已有客人") && bar.queryTable("T1").equals(before);
    }

    private static boolean ac21() {
        BarSystem bar = new BarSystem();
        bar.openTable("T1", wang, 2);
        bar.order("T1", c01, 2);
        bar.order("T1", h01, 1);
        String msg = bar.checkout("T1");
        return msg.equals("成功：T1 結帳，應付 1230 元")
                && bar.queryTable("T1").equals("T1 目前是空桌");
    }

    private static boolean ac22() {
        BarSystem bar = new BarSystem();
        bar.openTable("T3", chen, 1);
        bar.order("T3", c02, 2);
        bar.order("T3", h01, 1);
        return bar.checkout("T3").equals("成功：T3 結帳，應付 1080 元");
    }

    private static boolean ac23() {
        BarSystem bar = new BarSystem();
        bar.openTable("T2", lee, 3);
        bar.order("T2", c02, 1);
        return bar.checkout("T2").equals("成功：T2 結帳，未達低消，應付 1200 元");
    }

    private static boolean ac24() {
        BarSystem bar = new BarSystem();
        String msg = bar.checkout("T4");
        return msg.equals("拒絕：T4 尚未開桌")
                && bar.queryTable("T4").equals("T4 目前是空桌");
    }

    /** AC-3.1、AC-3.2 共用的前提 */
    private static BarSystem twoTables() {
        BarSystem bar = new BarSystem();
        bar.openTable("T1", wang, 2);
        bar.order("T1", c01, 2);
        bar.order("T1", h01, 1);
        bar.openTable("T2", lee, 3);
        return bar;
    }

    private static boolean ac31() {
        String expected = "T1｜王小明（會員）2人｜共 3 份｜小計 1300 元\n"
                + "T2｜李小華（一般客）3人｜共 0 份｜小計 0 元";
        return twoTables().queryAll().equals(expected);
    }

    private static boolean ac32() {
        return twoTables().queryTable("T2").equals("T2｜李小華（一般客）3人｜共 0 份｜小計 0 元");
    }

    private static boolean ac33() {
        BarSystem bar = new BarSystem();
        return bar.queryAll().equals("目前沒有營業中的桌")
                && bar.queryTable("T1").equals("T1 目前是空桌");
    }
}

// 酒吧點單結帳系統
// 對應規格：第 4 節「酒單」16 個品項、AC-4.1

// 類別：MenuData（酒單資料）
// 意義：店裡的正式酒單，12 款調酒與 4 款餐點，順序與 spec.md 第 4 節的表格相同。
// 作用：用一個方法把 16 個品項依序加進系統。Main（展示）和 AcceptanceCheck（驗收）都呼叫它，
//       酒單只寫在這一個地方，展示和驗收用的一定是同一份。
// 為什麼是 static 方法：這個方法不需要記住任何資料，只負責「把酒單加進去」，
//       所以不必先 new MenuData()，直接寫 MenuData.addAllTo(system)（和 main 一樣是 static，第 1 週）。
public class MenuData {
    // addAllTo：把 16 個品項依序加進 system 的酒單。
    // 調酒 new Cocktail、餐點 new Food，但 addMenuItem 的參數型態是 MenuItem，兩種都能傳進去（多型）。
    public static void addAllTo(BarSystem system) {
        system.addMenuItem(new Cocktail("C01", "長島冰茶", 350, "伏特加、琴酒、蘭姆酒、龍舌蘭、橙酒與檸檬可樂"));
        system.addMenuItem(new Cocktail("C02", "莫希托", 300, "白蘭姆酒、薄荷、萊姆、砂糖與蘇打水"));
        system.addMenuItem(new Cocktail("C03", "經典瑪格麗特", 380, "龍舌蘭、橙酒與萊姆汁，酸甜清爽"));
        system.addMenuItem(new Cocktail("C04", "柯夢波丹", 360, "伏特加、橙酒、蔓越莓與萊姆汁"));
        system.addMenuItem(new Cocktail("C05", "威士忌酸", 340, "波本威士忌、檸檬汁與糖漿，酸甜順口"));
        system.addMenuItem(new Cocktail("C06", "琴通寧", 320, "琴酒、通寧水與新鮮萊姆"));
        system.addMenuItem(new Cocktail("C07", "古典", 420, "波本威士忌、苦精與方糖"));
        system.addMenuItem(new Cocktail("C08", "尼格羅尼", 400, "琴酒、苦艾酒與金巴利"));
        system.addMenuItem(new Cocktail("C09", "黛綺莉", 330, "白蘭姆酒、萊姆汁與糖"));
        system.addMenuItem(new Cocktail("C10", "椰林飄香", 390, "蘭姆酒、鳳梨汁與椰奶"));
        system.addMenuItem(new Cocktail("C11", "濃縮馬丁尼", 430, "伏特加、咖啡利口酒與濃縮咖啡"));
        system.addMenuItem(new Cocktail("C12", "荔枝馬丁尼", 410, "伏特加、荔枝利口酒與萊姆汁"));
        system.addMenuItem(new Food("F01", "炸物拼盤", 600, "雞塊、薯條、洋蔥圈與甜不辣"));
        system.addMenuItem(new Food("F02", "起司拼盤", 420, "三種起司、蘇打餅與果乾"));
        system.addMenuItem(new Food("F03", "松露薯條", 280, "粗薯條撒上松露鹽與帕瑪森起司"));
        system.addMenuItem(new Food("F04", "炙燒牛肉捲", 480, "炙燒牛肉片捲生菜與洋蔥，附特製醬"));
    }
}

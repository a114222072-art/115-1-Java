// 酒吧點單結帳系統
// 對應規格：R2（身分分一般客、會員、VIP）、AC-1.1（訊息顯示姓名與身分）

// 介面：Customer（客人）
// 意義：凡是來店的客人，都要能回答「你叫什麼」「你是什麼身分」。
// 作用：BarSystem 只透過 Customer 介面和客人打交道，不必知道對方是一般客、會員還是 VIP。
// 為什麼用介面、不用抽象類別：三種身分之間沒有共同的程式碼要繼承，只是「都會回答同樣的問題」。
public interface Customer {
    // getName：回傳客人姓名，例如「王小明」。
    String getName();

    // getTypeName：回傳身分名稱，例如「會員」。
    String getTypeName();

    // getPricePercent：回傳調酒要付原價的百分之幾。一般客 100、會員 90（9 折）、VIP 80（8 折）。
    // 用整數百分比而不用 0.9 這種小數，是為了全程用 int 計算，避免小數誤差（規則 R3 無條件捨去）。
    int getPricePercent();
}

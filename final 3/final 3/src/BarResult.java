// 酒吧點單結帳系統
// 對應規格：第 4 節「訊息格式」；每條 AC 都用它判斷成功或拒絕

// 類別：BarResult（一次操作的結果）
// 意義：開桌、點單、結帳都可能成功或被拒絕，拒絕時還要說明原因；結帳成功時還有應付金額。
// 作用：把「成功與否、要顯示的訊息、金額」三件事包成一個物件回傳。
//       被拒絕時不用例外處理（第 12 週才教），而是回傳 success 為 false 的結果，呼叫端用 if 判斷。
public class BarResult {
    // success：true 代表成功，false 代表被拒絕。被拒絕時系統資料完全不變（規則 R7）。
    private final boolean success;
    // message：要顯示給外場人員看的一行訊息，例如「拒絕：T1 已有客人」。
    private final String message;
    // amount：結帳時的應付金額；開桌、點單或被拒絕時都是 0。
    private final int amount;

    // 建構子：一次給齊三項資料。
    public BarResult(boolean success, String message, int amount) {
        this.success = success;
        this.message = message;
        this.amount = amount;
    }

    // isSuccess：回傳是否成功。
    public boolean isSuccess() {
        return success;
    }

    // getMessage：回傳要顯示的訊息。
    public String getMessage() {
        return message;
    }

    // getAmount：回傳應付金額。
    public int getAmount() {
        return amount;
    }
}

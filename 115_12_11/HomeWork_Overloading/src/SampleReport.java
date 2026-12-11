// 類別：SampleReport（樣本報表）
// 意義：地面站的報表工具，所有方法都叫 print，靠「參數不同」區分（多載）。
public class SampleReport {
    // print（共用報表）：印出一行「<標籤> 樣本數=<數量>」，任何實作 SampleSource 的物件都能傳入。
    public static void print(String label, SampleSource source) {
        // 共用報表只讀取樣本數，適用於車輛及樣本盒。
        print(label, source.getSamples());
    }

    // TODO 1：新增 Rover 版的詳報，讀取樣本數與能源。
    public static void print(String label, Rover rover) {
        // 因為參數型態指定為 Rover，編譯器看到 Rover 型態時會優先選這個版本
        System.out.println(label + " 樣本數=" + rover.getSamples() + " 能源=" + rover.getEnergy());
    }

    // TODO 3：新增 int 版，並由共用報表轉交相同的輸出格式。
    public static void print(String label, int samples) {
        // 直接傳入整數數量時使用，輸出格式與共用報表一致
        System.out.println(label + " 樣本數=" + samples);
    }
}
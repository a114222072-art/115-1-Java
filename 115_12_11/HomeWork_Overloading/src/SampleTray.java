// 類別：SampleTray（樣本盒）
// 意義：單純存放樣本數量的容器，實作 SampleSource 介面以便交給報表工具。
public class SampleTray implements SampleSource {
    private int samples;                                        // 儲存樣本盒內的樣本數量

    // 建構子：初始化樣本數量（若傳入負數則防呆設為 0）
    public SampleTray(int samples) {
        this.samples = Math.max(0, samples);                    // 確保樣本數不為負數
    }

    // 實作 SampleSource 介面的 getSamples() 方法
    @Override
    public int getSamples() {
        return samples;                                         // 回傳目前的樣本數（不改變狀態）
    }
}
import java.util.ArrayList;                                     // 匯入 ArrayList，用來動態儲存採集到的樣本
import java.util.List;                                          // 匯入 List 介面

public class SampleTray {
    private String trayId;                                      // 樣本盤編號
    private double maxCapacity;                                 // 樣本盤最大承重上限（公斤）
    private List<Double> sampleWeights;                         // 儲存每個樣本重量的清單

    // 建構子 1：指定編號與最大承重上限
    public SampleTray(String trayId, double maxCapacity) {
        this.trayId = trayId;                                   // 初始化樣本盤編號
        this.maxCapacity = maxCapacity;                         // 初始化最大承重上限
        this.sampleWeights = new ArrayList<>();                 // 建立空的樣本清單
    }

    // 建構子 2：僅指定最大承重上限（預設編號為 "TRAY-01"）
    public SampleTray(double maxCapacity) {
        this("TRAY-01", maxCapacity);                           // 呼叫上方的建構子進行初始化
    }

    // 加入新樣本（若超過承重上限則拒絕加入並回傳 false）
    public boolean addSample(double weight) {
        if (weight <= 0) {                                      // 檢查樣本重量是否合法（必須大於 0）
            return false;                                       // 重量不合法，加入失敗
        }
        if (getCurrentWeight() + weight > maxCapacity) {        // 檢查加入後是否會超過最大承重上限
            System.out.println("警告：超過樣本盤最大承重上限，無法裝載！");
            return false;                                       // 超過上限，加入失敗
        }
        sampleWeights.add(weight);                              // 將樣本重量加入清單
        return true;                                            // 加入成功
    }

    // 計算目前樣本盤內的總重量
    public double getCurrentWeight() {
        double total = 0.0;                                     // 宣告總重量累加變數
        for (double w : sampleWeights) {                        // 走訪清單中的每一個樣本重量
            total += w;                                         // 累加重量
        }
        return total;                                           // 回傳目前總重量
    }

    // 取得目前已採集的樣本數量
    public int getSampleCount() {
        return sampleWeights.size();                            // 回傳清單元素個數
    }

    // 清空樣本盤（例如任務結束卸載樣本時使用）
    public void clearTray() {
        sampleWeights.clear();                                  // 清除清單內所有樣本
    }

    // Getter 方法
    public String getTrayId() {
        return trayId;                                          // 回傳樣本盤編號
    }

    public double getMaxCapacity() {
        return maxCapacity;                                     // 回傳最大承重上限
    }

    @Override
    public String toString() {
        return String.format("SampleTray[%s]: %d 個樣本, 目前重量 %.2f / %.2f kg",
                trayId, getSampleCount(), getCurrentWeight(), maxCapacity); // 格式化輸出樣本盤狀態
    }
}
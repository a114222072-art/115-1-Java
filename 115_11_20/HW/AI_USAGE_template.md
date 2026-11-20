# 第七週AI使用紀錄

姓名／學號：嚴心妤  A114222072
工具及來源：Gemini、教師示範觀察


## 精簡紀錄

| 使用目的與Prompt摘要（註明來源） | 採納／拒絕與理由 | 本人驗證：預期、實際、證據位置 | 最終修改與commit |
|---|---|---|---|
| （教師示範觀察）觀察教師示範複製 `spendEnergy` 規格註解請 AI 生成扣能邏輯，並重構 `explore` 改用 `spendEnergy`、`addSamples` 與 `countAction`[cite: 11]。 | 採納：教師示範將扣能條件（`amount <= 0 \|\| amount > energy`）集中於 `protected` 方法，避免子類別直接修改父類別 `private` 欄位[cite: 11]。 | 預期：重構後原有探索與掃描行為維持不變[cite: 11]。<br>實際：對照 `Rover_old` 確認邏輯一致[cite: 11]。<br>證據位置：課堂示範筆記與 `Rover.java`[cite: 11]。 | 參考教師示範結構完成 `Rover.java` 重構 |
| （Gemini）貼上第 7 週 `Rover.java`、`HeavyRover.java` 與 `HeavyRoverTry.java` 規格，請 AI 協助補齊 `scan` 重構與 `HeavyRover` 的 `drill()` 實作。 | 採納：AI 遵守不重複宣告父類別 `private` 欄位的規範，只新增 `drillCount`，並在 `drill()` 開頭先檢查 `isStopped()` 後才呼叫父類別 `protected` 方法更新狀態。 | 預期：執行 `HeavyRoverTry` 後，鑽探、探索與各項邊界狀態（12/3/1/1、6/5/2/1、7/0/0/0、0/3/1/1、0/0/0/0、20/5/0/0）皆印出「相符」。<br>實際：本地執行 `HeavyRoverTry.java`，15 項檢查全部印出「相符」[cite: 9]。<br>證據位置：115_11_20/HW/HeavyRoverTry.java 終端機執行輸出[cite: 3, 5]。 | 完成 Rover.java 與 HeavyRover.java 並通過測試（請填你的 commit，如：`[AI] 完成第七週作業`） |

## 反思

- 哪個案例讓我發現「回成功卻沒更新正確狀態」：在觀看範本與程式碼結構時發現，如果子類別 `HeavyRover` 因為父類別 `Rover` 的 `energy`、`samples`、`actionCount` 是 `private` 而重新宣告同名欄位（欄位遮蔽），雖然 `drill()` 會回傳「成功」，但父類別的 `getEnergy()`、`getSamples()` 讀到的仍然是舊數值（例如鑽探後預期 `12/3/1/1`，卻變成 `20/0/0/1`）。必須透過父類別提供的 `protected` 輔助方法（`spendEnergy`、`addSamples`、`countAction`）才能正確更新父類別狀態。
- 我保留或拒絕AI建議的理由：保留並採納 AI 提供的 `Rover.java` 與 `HeavyRover.java` 實作，因為程式碼完全符合講義與教師示範的封裝要求——在 `HeavyRover` 中只新增 `drillCount` 欄位，不重複宣告父類別欄位，且在 `drill()` 中先檢查 `isStopped()` 與能源是否足夠，確認成功後才整組更新樣本與計次[cite: 11]。
- 我仍無法解釋或尚未完成的部分：目前 `HeavyRoverTry.java`（15 項全相符）與 `MissionLog.java` 皆已編譯並通過測試，暫無未完成部分[cite: 5, 7, 9]。
- ![](https://picgocloud.com/m/kabfgag0/f7fe4776-9a4f-4566-8e0e-50fef41703aa.png)
- ![](https://picgocloud.com/m/kabfgag0/edd6ce1a-1984-4a52-8852-1017ae10594b.png)
- ![](https://picgocloud.com/m/kabfgag0/dd81df29-cc32-4b7e-a040-49252044bb42.png)
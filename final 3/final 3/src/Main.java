// 酒吧點單結帳系統
// 圖形介面進入點：啟動 Swing 桌況與酒單介面。
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            UIManager.put("OptionPane.background", new java.awt.Color(35, 34, 48));
            UIManager.put("Panel.background", new java.awt.Color(35, 34, 48));
            UIManager.put("OptionPane.messageForeground", java.awt.Color.WHITE);
            new BarFrame().setVisible(true);
        });
    }
}

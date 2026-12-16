public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            javax.swing.UIManager.put("OptionPane.background", new java.awt.Color(35, 34, 48));
            javax.swing.UIManager.put("Panel.background", new java.awt.Color(35, 34, 48));
            javax.swing.UIManager.put("OptionPane.messageForeground", java.awt.Color.WHITE);
            BarFrame frame = new BarFrame();
            frame.setVisible(true);
        });
    }
}

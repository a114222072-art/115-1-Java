import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class BarFrame extends JFrame {
    private static final Color INK = new Color(20, 19, 28);
    private static final Color PANEL = new Color(35, 34, 48);
    private static final Color PANEL_2 = new Color(44, 42, 61);
    private static final Color GOLD = new Color(235, 184, 93);
    private static final Color CORAL = new Color(244, 119, 104);
    private static final Color CYAN = new Color(119, 205, 211);
    private static final Color MUTED = new Color(169, 166, 184);

    private final Font baseFont = new Font("Microsoft JhengHei", Font.PLAIN, 12);
    private final BarSystem bar = new BarSystem();
    private final String[] tableIds = {"T1", "T2", "T3", "T4"};

    private String selectedTable = "T1";
    private JPanel tableGrid;
    private JLabel statusLabel;
    private JLabel selectedLabel;
    private JLabel pageTitle;
    private JPanel viewCards;
    private CardLayout viewLayout;
    private JPanel recordPanel;
    private JPanel navMenu;

    public BarFrame() {
        super("Lumen Bar - 酒吧營運系統");
        for (String tableId : tableIds) {
            bar.addTable(tableId);
        }
        MenuData.addAllTo(bar);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1180, 760);
        setMinimumSize(new Dimension(960, 650));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        add(createSidebar(), BorderLayout.WEST);
        add(createMain(), BorderLayout.CENTER);
    }

    private Font font(int style, float size) {
        return baseFont.deriveFont(style, size);
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(17, 16, 24));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.setColor(new Color(235, 184, 93, 18));
                g2.fillOval(-70, getHeight() - 230, 260, 260);
                g2.dispose();
            }
        };
        sidebar.setPreferredSize(new Dimension(230, 0));
        sidebar.setBorder(new EmptyBorder(28, 24, 24, 20));

        JLabel brand = new JLabel("<html><span style='font-size:24px'>LUMEN</span>"
                + "<br><span style='color:#EBAF66; font-size:11px'>BAR &amp; LOUNGE</span></html>");
        brand.setForeground(Color.WHITE);
        sidebar.add(brand, BorderLayout.NORTH);

        navMenu = new JPanel();
        navMenu.setOpaque(false);
        navMenu.setLayout(new BoxLayout(navMenu, BoxLayout.Y_AXIS));
        navMenu.setBorder(new EmptyBorder(38, 0, 0, 0));
        navMenu.add(navItem("▦  桌況總覽", "桌況總覽", "OVERVIEW", true));
        navMenu.add(Box.createVerticalStrut(8));
        navMenu.add(navItem("◆  今日酒單", "今日酒單", "MENU", false));
        navMenu.add(Box.createVerticalStrut(8));
        navMenu.add(navItem("◷  營業紀錄", "營業紀錄", "RECORD", false));

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);
        statusLabel = new JLabel("●  系統營運中");
        statusLabel.setForeground(CYAN);
        statusLabel.setFont(font(Font.BOLD, 12f));
        bottom.add(statusLabel, BorderLayout.SOUTH);
        sidebar.add(navMenu, BorderLayout.CENTER);
        sidebar.add(bottom, BorderLayout.SOUTH);
        return sidebar;
    }

    private JLabel navItem(String text, String title, String viewName, boolean active) {
        JLabel label = new JLabel(text);
        label.setForeground(active ? GOLD : MUTED);
        label.setFont(font(active ? Font.BOLD : Font.PLAIN, 14f));
        label.setBorder(new EmptyBorder(10, 14, 10, 14));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        label.setOpaque(active);
        label.setBackground(active ? new Color(235, 184, 93, 20) : new Color(0, 0, 0, 0));
        label.setMaximumSize(new Dimension(190, 42));
        label.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        label.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                setActiveNav(label);
                switchView(viewName, title);
            }
        });
        return label;
    }

    private void setActiveNav(JLabel activeLabel) {
        for (Component component : navMenu.getComponents()) {
            if (component instanceof JLabel) {
                JLabel label = (JLabel) component;
                boolean active = label == activeLabel;
                label.setForeground(active ? GOLD : MUTED);
                label.setFont(font(active ? Font.BOLD : Font.PLAIN, 14f));
                label.setOpaque(active);
                label.setBackground(active ? new Color(235, 184, 93, 20) : new Color(0, 0, 0, 0));
            }
        }
        navMenu.repaint();
    }

    private JPanel createMain() {
        JPanel main = new JPanel(new BorderLayout(20, 18)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setPaint(new GradientPaint(0, 0, INK, getWidth(), getHeight(), new Color(28, 27, 40)));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        main.setBorder(new EmptyBorder(24, 26, 24, 26));

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        pageTitle = new JLabel("桌況總覽");
        pageTitle.setForeground(Color.WHITE);
        pageTitle.setFont(font(Font.BOLD, 26f));
        selectedLabel = new JLabel("選取桌次：T1");
        selectedLabel.setForeground(MUTED);
        selectedLabel.setFont(font(Font.BOLD, 13f));
        header.add(pageTitle, BorderLayout.WEST);
        header.add(selectedLabel, BorderLayout.EAST);

        viewLayout = new CardLayout();
        viewCards = new JPanel(viewLayout);
        viewCards.setOpaque(false);

        JPanel overview = new JPanel(new GridLayout(1, 2, 18, 0));
        overview.setOpaque(false);
        overview.add(createTableSection());
        overview.add(createFullMenuPanel());
        viewCards.add(overview, "OVERVIEW");

        JPanel fullMenu = new JPanel(new BorderLayout());
        fullMenu.setOpaque(false);
        fullMenu.add(createFullMenuPanel(), BorderLayout.CENTER);
        viewCards.add(fullMenu, "MENU");

        recordPanel = createRecordPanel();
        viewCards.add(recordPanel, "RECORD");
        main.add(header, BorderLayout.NORTH);
        main.add(viewCards, BorderLayout.CENTER);
        refreshTables();
        return main;
    }

    private void switchView(String viewName, String title) {
        pageTitle.setText(title);
        viewLayout.show(viewCards, viewName);
        if ("RECORD".equals(viewName)) refreshRecordPanel();
    }

    private JPanel createTableSection() {
        JPanel section = new JPanel(new BorderLayout(0, 12));
        section.setOpaque(false);
        tableGrid = new JPanel(new GridLayout(2, 2, 12, 12));
        tableGrid.setOpaque(false);
        section.add(tableGrid, BorderLayout.CENTER);

        JPanel actions = new JPanel(new GridLayout(1, 3, 8, 0));
        actions.setOpaque(false);
        actions.setPreferredSize(new Dimension(0, 46));
        actions.add(actionButton("開桌", GOLD, this::openTable));
        actions.add(actionButton("結帳", CORAL, this::checkout));
        actions.add(actionButton("查詢桌況", PANEL_2, this::queryTable));
        section.add(actions, BorderLayout.SOUTH);
        return section;
    }

    private JButton actionButton(String text, Color color, Runnable action) {
        JButton button = new JButton(text);
        button.setForeground(color.equals(PANEL_2) ? Color.WHITE : INK);
        button.setBackground(color);
        button.setFont(font(Font.BOLD, 13f));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.addActionListener(e -> action.run());
        return button;
    }

    private JPanel createFullMenuPanel() {
        JPanel grid = new JPanel();
        grid.setOpaque(false);
        grid.setLayout(new BoxLayout(grid, BoxLayout.Y_AXIS));
        grid.setBorder(new EmptyBorder(4, 0, 4, 0));

        for (MenuItem item : bar.getMenuItems()) {
            grid.add(menuCard(item));
            grid.add(Box.createVerticalStrut(10));
        }

        JScrollPane scroll = new JScrollPane(grid);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    private JPanel menuCard(MenuItem item) {
        boolean food = "餐點".equals(item.getKindName());
        JPanel card = new JPanel(new BorderLayout(14, 0));
        card.setBackground(PANEL);
        card.setBorder(new EmptyBorder(12, 12, 12, 12));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 116));
        card.setPreferredSize(new Dimension(360, 116));
        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                orderItem(item);
            }
        });

        JLabel icon = new JLabel(food ? "🍽" : "🍸");
        icon.setFont(font(Font.PLAIN, 34f));
        icon.setForeground(food ? CYAN : GOLD);
        icon.setHorizontalAlignment(SwingConstants.CENTER);
        icon.setPreferredSize(new Dimension(76, 76));
        card.add(icon, BorderLayout.WEST);

        JPanel info = new JPanel();
        info.setOpaque(false);
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        JLabel code = new JLabel(item.getCode() + "  ·  " + item.getKindName().toUpperCase());
        code.setForeground(food ? CYAN : GOLD);
        code.setFont(font(Font.BOLD, 10f));
        JLabel title = new JLabel(item.getName());
        title.setForeground(Color.WHITE);
        title.setFont(font(Font.BOLD, 17f));
        JLabel description = new JLabel("<html><div style='width:210px'>" + item.getDescription() + "</div></html>");
        description.setForeground(MUTED);
        description.setFont(font(Font.PLAIN, 10f));
        JLabel cost = new JLabel("NT$ " + item.getPrice());
        cost.setForeground(MUTED);
        cost.setFont(font(Font.BOLD, 13f));
        info.add(code);
        info.add(Box.createVerticalStrut(3));
        info.add(title);
        info.add(Box.createVerticalStrut(3));
        info.add(description);
        info.add(Box.createVerticalStrut(3));
        info.add(cost);
        card.add(info, BorderLayout.CENTER);

        JButton add = new JButton("+");
        add.setPreferredSize(new Dimension(38, 38));
        add.setBackground(food ? CYAN : GOLD);
        add.setForeground(INK);
        add.setFont(font(Font.BOLD, 20f));
        add.setBorderPainted(false);
        add.setFocusPainted(false);
        add.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        add.addActionListener(e -> orderItem(item));
        card.add(add, BorderLayout.EAST);
        return card;
    }

    private JPanel createRecordPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(4, 0, 0, 0));

        JList<String> list = new JList<>(new DefaultListModel<>());
        list.setName("營業紀錄清單");
        list.setOpaque(true);
        list.setBackground(PANEL);
        list.setForeground(Color.WHITE);
        list.setFont(font(Font.PLAIN, 14f));
        list.setFixedCellHeight(44);
        list.setBorder(new EmptyBorder(8, 12, 8, 12));
        JScrollPane scroll = new JScrollPane(list);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(76, 74, 94)));
        scroll.getViewport().setBackground(PANEL);
        panel.add(scroll, BorderLayout.CENTER);
        panel.putClientProperty("recordList", list);

        JButton clear = actionButton("清除紀錄", PANEL_2, () -> {
            bar.clearRecords();
            refreshRecordPanel();
            showStatus("已清除營業紀錄");
        });
        clear.setPreferredSize(new Dimension(0, 46));
        panel.add(clear, BorderLayout.SOUTH);
        return panel;
    }

    private void refreshRecordPanel() {
        JList<?> list = (JList<?>) recordPanel.getClientProperty("recordList");
        if (list == null) return;
        DefaultListModel<String> model = new DefaultListModel<>();
        ArrayList<String> records = bar.recordReport();
        for (String record : records) model.addElement(record);
        @SuppressWarnings("unchecked")
        JList<String> recordList = (JList<String>) list;
        recordList.setModel(model);
    }

    private void refreshTables() {
        tableGrid.removeAll();
        for (String tableId : tableIds) {
            tableGrid.add(createTableCard(tableId));
        }
        tableGrid.revalidate();
        tableGrid.repaint();
    }

    private JPanel createTableCard(String tableId) {
        boolean selected = tableId.equals(selectedTable);
        boolean open = bar.isOpen(tableId);
        JPanel card = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(selected ? new Color(235, 184, 93, 32) : PANEL);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 18, 18));
                g2.setColor(selected ? GOLD : new Color(76, 74, 94));
                g2.setStroke(new BasicStroke(selected ? 2f : 1f));
                g2.draw(new RoundRectangle2D.Float(1, 1, getWidth() - 2, getHeight() - 2, 18, 18));
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        card.setBorder(new EmptyBorder(14, 16, 12, 16));
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                selectedTable = tableId;
                selectedLabel.setText("選取桌次：" + tableId);
                refreshTables();
            }
        });

        JLabel tableName = new JLabel(tableId);
        tableName.setForeground(selected ? GOLD : Color.WHITE);
        tableName.setFont(font(Font.BOLD, 18f));
        card.add(tableName, BorderLayout.NORTH);

        JPanel body = new JPanel();
        body.setOpaque(false);
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        if (open) {
            Table table = bar.getTable(tableId);
            Customer customer = table.getCustomer();
            JLabel customerLabel = new JLabel(customer.getName() + "  ·  " + table.getPeople() + "人");
            customerLabel.setForeground(Color.WHITE);
            customerLabel.setFont(font(Font.BOLD, 14f));
            JLabel detail = new JLabel(table.getTotalQuantity() + " 品項  ·  小計 NT$ "
                    + table.getOriginalSubtotal());
            detail.setForeground(MUTED);
            detail.setFont(font(Font.PLAIN, 12f));
            body.add(Box.createVerticalStrut(14));
            body.add(customerLabel);
            body.add(Box.createVerticalStrut(6));
            body.add(detail);
        } else {
            JLabel empty = new JLabel("等待客人入座");
            empty.setForeground(MUTED);
            empty.setFont(font(Font.PLAIN, 13f));
            body.add(Box.createVerticalStrut(24));
            body.add(empty);
        }
        card.add(body, BorderLayout.CENTER);
        return card;
    }

    private void openTable() {
        if (bar.isOpen(selectedTable)) {
            showStatus("拒絕：" + selectedTable + " 已有客人");
            return;
        }

        JTextField nameField = new JTextField("客人" + selectedTable.substring(1));
        JComboBox<String> typeField = new JComboBox<>(new String[]{"一般客", "會員", "VIP"});
        JSpinner peopleField = new JSpinner(new SpinnerNumberModel(2, 1, 10, 1));
        JPanel form = new JPanel(new GridLayout(3, 2, 10, 12));
        form.setBorder(new EmptyBorder(8, 8, 8, 8));
        form.add(new JLabel("客人姓名"));
        form.add(nameField);
        form.add(new JLabel("客人身分"));
        form.add(typeField);
        form.add(new JLabel("人數"));
        form.add(peopleField);

        int result = JOptionPane.showConfirmDialog(this, form, "開桌 " + selectedTable,
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result != JOptionPane.OK_OPTION) return;

        String name = nameField.getText().trim();
        if (name.isEmpty()) name = "未命名客人";
        String type = (String) typeField.getSelectedItem();
        int people = (Integer) peopleField.getValue();
        Customer customer;
        if ("會員".equals(type)) customer = new MemberCustomer(name);
        else if ("VIP".equals(type)) customer = new VipCustomer(name);
        else customer = new RegularCustomer(name);

        BarResult openResult = bar.openTable(customer, people, selectedTable);
        showStatus(openResult.getMessage());
        refreshTables();
        refreshRecordPanel();
    }

    private void orderItem(MenuItem item) {
        BarResult result = bar.order(selectedTable, item.getCode(), 1);
        showStatus(result.getMessage());
        refreshTables();
        refreshRecordPanel();
    }

    private void checkout() {
        BarResult result = bar.checkout(selectedTable);
        showStatus(result.getMessage());
        refreshTables();
        refreshRecordPanel();
    }

    private void queryTable() {
        ArrayList<String> lines = bar.tableReport(selectedTable);
        showStatus(lines.get(0));
    }

    private void showStatus(String message) {
        statusLabel.setText("●  " + message);
        statusLabel.setToolTipText(message);
        statusLabel.setForeground(CYAN);
    }
}

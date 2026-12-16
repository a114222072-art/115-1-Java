import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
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
    private static final Font BASE_FONT =
            new Font("Microsoft JhengHei", Font.PLAIN, 12);
    private static Font font(int style, float size) {
        return BASE_FONT.deriveFont(style, size);
    }

    private final BarSystem bar = new BarSystem();
    private final Item longIsland = new Cocktail("C01", "長島冰茶", 350);
    private final Item mojito = new Cocktail("C02", "莫希托", 300);
    private final Item margarita = new Cocktail("C03", "經典瑪格麗特", 380);
    private final Item cosmopolitan = new Cocktail("C04", "柯夢波丹", 360);
    private final Item whiskeySour = new Cocktail("C05", "威士忌酸", 340);
    private final Item ginTonic = new Cocktail("C06", "琴通寧", 320);
    private final Item oldFashioned = new Cocktail("C07", "古典", 420);
    private final Item negroni = new Cocktail("C08", "尼格羅尼", 400);
    private final Item daiquiri = new Cocktail("C09", "黛綺莉", 330);
    private final Item pinaColada = new Cocktail("C10", "椰林飄香", 390);
    private final Item espressoMartini = new Cocktail("C11", "濃縮馬丁尼", 430);
    private final Item lycheeMartini = new Cocktail("C12", "荔枝馬丁尼", 410);
    private final Item doubleApple = new Hookah("H01", "雙蘋果", 600);
    private final Item grapeMint = new Hookah("H02", "葡萄薄荷", 620);
    private final Item watermelon = new Hookah("H03", "西瓜冰沙", 580);
    private final Item blueberry = new Hookah("H04", "藍莓覆盆子", 640);
    private final Map<String, TableState> states = new LinkedHashMap<>();

    private String selectedTable = "T1";
    private JPanel tableGrid;
    private JLabel statusLabel;
    private JLabel selectedLabel;
    private JLabel pageTitle;
    private JPanel viewCards;
    private CardLayout viewLayout;
    private final ArrayList<String> records = new ArrayList<>();
    private JPanel recordPanel;
    private JPanel navMenu;

    public BarFrame() {
        super("Lumen Bar - 酒吧營運系統");
        for (int i = 1; i <= 4; i++) {
            states.put("T" + i, new TableState());
        }
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1180, 760);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(960, 650));
        setLayout(new BorderLayout());

        add(createSidebar(), BorderLayout.WEST);
        add(createMain(), BorderLayout.CENTER);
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
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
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
        if ("RECORD".equals(viewName)) {
            refreshRecordPanel();
        }
    }

    private JPanel createTableSection() {
        JPanel section = new JPanel(new BorderLayout(0, 12));
        section.setOpaque(false);
        tableGrid = new JPanel(new GridLayout(2, 2, 12, 12));
        tableGrid.setOpaque(false);
        section.add(tableGrid, BorderLayout.CENTER);
        section.add(createTableActions(), BorderLayout.SOUTH);
        return section;
    }

    private JPanel createTableActions() {
        JPanel actions = new JPanel(new GridLayout(1, 3, 8, 0));
        actions.setOpaque(false);
        actions.setPreferredSize(new Dimension(0, 46));
        actions.add(actionButton("開桌", GOLD, this::openTable));
        actions.add(actionButton("結帳", CORAL, this::checkout));
        actions.add(actionButton("清除盤面", PANEL_2, this::clearSelection));
        return actions;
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

    private JPanel createMenuPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setOpaque(false);
        JPanel cards = new JPanel();
        cards.setOpaque(false);
        cards.setLayout(new BoxLayout(cards, BoxLayout.Y_AXIS));
        cards.add(menuCard("M01", "經典調酒", "長島冰茶", "350", longIsland, false));
        cards.add(Box.createVerticalStrut(10));
        cards.add(menuCard("M02", "清爽調酒", "莫希托", "300", mojito, false));
        cards.add(Box.createVerticalStrut(10));
        cards.add(menuCard("H01", "精品水煙", "雙蘋果", "600", doubleApple, true));
        panel.add(cards, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createFullMenuPanel() {
        JPanel grid = new JPanel(new GridLayout(0, 1, 0, 10));
        grid.setOpaque(false);
        grid.setBorder(new EmptyBorder(4, 0, 4, 0));

        grid.add(menuCard("C01", "經典調酒", "長島冰茶", "350", longIsland, false));
        grid.add(menuCard("C02", "清爽調酒", "莫希托", "300", mojito, false));
        grid.add(menuCard("C03", "經典調酒", "經典瑪格麗特", "380", margarita, false));
        grid.add(menuCard("C04", "雞尾酒", "柯夢波丹", "360", cosmopolitan, false));
        grid.add(menuCard("C05", "經典調酒", "威士忌酸", "340", whiskeySour, false));
        grid.add(menuCard("C06", "清爽調酒", "琴通寧", "320", ginTonic, false));
        grid.add(menuCard("C07", "威士忌調酒", "古典", "420", oldFashioned, false));
        grid.add(menuCard("C08", "義式調酒", "尼格羅尼", "400", negroni, false));
        grid.add(menuCard("C09", "蘭姆調酒", "黛綺莉", "330", daiquiri, false));
        grid.add(menuCard("C10", "熱帶調酒", "椰林飄香", "390", pinaColada, false));
        grid.add(menuCard("C11", "濃縮調酒", "濃縮馬丁尼", "430", espressoMartini, false));
        grid.add(menuCard("C12", "水果調酒", "荔枝馬丁尼", "410", lycheeMartini, false));
        grid.add(menuCard("H01", "精品水煙", "雙蘋果", "600", doubleApple, true));
        grid.add(menuCard("H02", "精品水煙", "葡萄薄荷", "620", grapeMint, true));
        grid.add(menuCard("H03", "精品水煙", "西瓜冰沙", "580", watermelon, true));
        grid.add(menuCard("H04", "精品水煙", "藍莓覆盆子", "640", blueberry, true));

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

    private JPanel menuCard(String code, String category, String name, String price,
                            Item item, boolean hookah) {
        JPanel card = new JPanel(new BorderLayout(14, 0));
        card.setBackground(PANEL);
        card.setBorder(new EmptyBorder(12, 12, 12, 12));
        card.setPreferredSize(new Dimension(360, 140));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 140));
        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                orderItem(item);
            }
        });

        Artwork art = new Artwork(hookah ? Type.HOOKAH : Type.COCKTAIL);
        art.setPreferredSize(new Dimension(92, 92));
        card.add(art, BorderLayout.WEST);

        JPanel info = new JPanel();
        info.setOpaque(false);
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        JLabel cat = new JLabel(code + "  ·  " + category.toUpperCase());
        cat.setForeground(hookah ? CYAN : GOLD);
        cat.setFont(font(Font.BOLD, 10f));
        JLabel title = new JLabel(name);
        title.setForeground(Color.WHITE);
        title.setFont(font(Font.BOLD, 18f));
        JLabel description = new JLabel("<html><div style='width:210px'>"
                + descriptionFor(code) + "</div></html>");
        description.setForeground(MUTED);
        description.setFont(font(Font.PLAIN, 10f));
        JLabel cost = new JLabel("NT$ " + price);
        cost.setForeground(MUTED);
        cost.setFont(font(Font.BOLD, 13f));
        info.add(cat);
        info.add(Box.createVerticalStrut(3));
        info.add(title);
        info.add(Box.createVerticalStrut(3));
        info.add(description);
        info.add(Box.createVerticalStrut(4));
        info.add(cost);
        card.add(info, BorderLayout.CENTER);

        JButton add = new JButton("+");
        add.setPreferredSize(new Dimension(38, 38));
        add.setBackground(hookah ? CYAN : GOLD);
        add.setForeground(INK);
        add.setFont(font(Font.BOLD, 20f));
        add.setBorderPainted(false);
        add.setFocusPainted(false);
        add.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        add.setToolTipText("點選 " + name);
        add.addActionListener(e -> orderItem(item));
        card.add(add, BorderLayout.EAST);
        return card;
    }

    private String descriptionFor(String code) {
        switch (code) {
            case "C01": return "伏特加、琴酒、蘭姆酒、龍舌蘭、橙酒與檸檬可樂";
            case "C02": return "白蘭姆酒、薄荷、萊姆、砂糖與蘇打水";
            case "C03": return "龍舌蘭、橙酒與萊姆汁，酸甜清爽";
            case "C04": return "伏特加、橙酒、蔓越莓與萊姆汁";
            case "C05": return "波本威士忌、檸檬汁與糖漿，酸甜順口";
            case "C06": return "琴酒、通寧水與新鮮萊姆";
            case "C07": return "波本威士忌、苦精與方糖";
            case "C08": return "琴酒、苦艾酒與金巴利";
            case "C09": return "白蘭姆酒、萊姆汁與糖";
            case "C10": return "蘭姆酒、鳳梨汁與椰奶";
            case "C11": return "伏特加、咖啡利口酒與濃縮咖啡";
            case "C12": return "伏特加、荔枝利口酒與萊姆汁";
            case "H01": return "蘋果與八角香氣，甜潤帶微辛";
            case "H02": return "葡萄果香搭配清涼薄荷";
            case "H03": return "清甜西瓜果香與沁涼口感";
            case "H04": return "藍莓果香融合微酸覆盆子";
            default: return "";
        }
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
            records.clear();
            refreshRecordPanel();
        });
        clear.setPreferredSize(new Dimension(0, 46));
        panel.add(clear, BorderLayout.SOUTH);
        return panel;
    }

    private void refreshRecordPanel() {
        JList<?> list = (JList<?>) recordPanel.getClientProperty("recordList");
        if (list == null) return;
        DefaultListModel<String> model = new DefaultListModel<>();
        for (int i = records.size() - 1; i >= 0; i--) {
            model.addElement(records.get(i));
        }
        if (model.isEmpty()) {
            model.addElement("目前尚無營業紀錄");
        }
        @SuppressWarnings("unchecked")
        JList<String> recordList = (JList<String>) list;
        recordList.setModel(model);
    }

    private void addRecord(String message) {
        records.add(message);
        if (recordPanel != null) {
            refreshRecordPanel();
        }
    }

    private void refreshTables() {
        tableGrid.removeAll();
        for (int i = 1; i <= 4; i++) {
            String id = "T" + i;
            tableGrid.add(createTableCard(id, states.get(id)));
        }
        tableGrid.revalidate();
        tableGrid.repaint();
    }

    private JPanel createTableCard(String id, TableState state) {
        boolean selected = id.equals(selectedTable);
        JPanel card = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(selected ? new Color(235, 184, 93, 32) : PANEL);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 18, 18));
                g2.setStroke(new BasicStroke(selected ? 2f : 1f));
                g2.setColor(selected ? GOLD : new Color(76, 74, 94));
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
                selectedTable = id;
                selectedLabel.setText("選取桌次：" + id);
                refreshTables();
            }
        });

        JLabel tableName = new JLabel(id);
        tableName.setForeground(selected ? GOLD : Color.WHITE);
        tableName.setFont(font(Font.BOLD, 18f));
        card.add(tableName, BorderLayout.NORTH);

        JPanel body = new JPanel();
        body.setOpaque(false);
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        if (state.open) {
            JLabel customer = new JLabel(state.customerName + "  ·  " + state.people + "人");
            customer.setForeground(Color.WHITE);
            customer.setFont(font(Font.BOLD, 14f));
            JLabel items = new JLabel(state.quantity + " 品項  ·  小計 NT$ " + state.subtotal);
            items.setForeground(MUTED);
            items.setFont(font(Font.PLAIN, 12f));
            body.add(Box.createVerticalStrut(14));
            body.add(customer);
            body.add(Box.createVerticalStrut(6));
            body.add(items);
        } else {
            JLabel empty = new JLabel("等待客人入座");
            empty.setForeground(MUTED);
            empty.setFont(font(Font.PLAIN, 13f));
            body.add(Box.createVerticalStrut(24));
            body.add(empty);
        }
        card.add(body, BorderLayout.CENTER);

        JPanel dotRow = new JPanel(new FlowLayout(FlowLayout.RIGHT, 4, 0));
        dotRow.setOpaque(false);
        dotRow.add(new Dot(state.open ? CORAL : new Color(92, 90, 108)));
        card.add(dotRow, BorderLayout.SOUTH);
        return card;
    }

    private void openTable() {
        TableState state = states.get(selectedTable);
        if (state.open) {
            showStatus("拒絕：" + selectedTable + " 已有客人");
            return;
        }

        JTextField nameField = new JTextField("客人" + selectedTable.substring(1));
        JComboBox<String> typeField = new JComboBox<>(new String[]{"一般客", "會員", "VIP"});
        JSpinner peopleField = new JSpinner(new SpinnerNumberModel(2, 1, 12, 1));
        JPanel form = new JPanel(new GridLayout(3, 2, 10, 12));
        form.setBorder(new EmptyBorder(8, 8, 8, 8));
        form.add(new JLabel("客人姓名")); form.add(nameField);
        form.add(new JLabel("客人身分")); form.add(typeField);
        form.add(new JLabel("人數")); form.add(peopleField);
        int result = JOptionPane.showConfirmDialog(this, form, "開桌 " + selectedTable,
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result != JOptionPane.OK_OPTION) return;

        String name = nameField.getText().trim();
        if (name.isEmpty()) name = "未命名客人";
        String type = (String) typeField.getSelectedItem();
        int people = (Integer) peopleField.getValue();
        String message = bar.openTable(selectedTable, new Customer(name, type), people);
        if (message.startsWith("成功")) {
            state.open = true;
            state.customerName = name;
            state.customerType = type;
            state.people = people;
            state.subtotal = 0;
            state.quantity = 0;
            showStatus(message);
            addRecord(message);
            refreshTables();
        } else {
            showStatus(message);
        }
    }

    private void orderItem(Item item) {
        TableState state = states.get(selectedTable);
        if (!state.open) {
            showStatus("拒絕：" + selectedTable + " 尚未開桌");
            return;
        }
        String message = bar.order(selectedTable, item, 1);
        if (message.startsWith("成功")) {
            state.quantity++;
            state.subtotal += item.getPrice();
            showStatus(message);
            addRecord(message);
            refreshTables();
        } else {
            showStatus(message);
        }
    }

    private void checkout() {
        TableState state = states.get(selectedTable);
        if (!state.open) {
            showStatus("拒絕：" + selectedTable + " 尚未開桌");
            return;
        }
        String message = bar.checkout(selectedTable);
        state.open = false;
        state.customerName = "";
        state.customerType = "";
        state.people = 0;
        state.subtotal = 0;
        state.quantity = 0;
        showStatus(message);
        addRecord(message);
        refreshTables();
    }

    private void clearSelection() {
        showStatus("目前選取桌次：" + selectedTable);
    }

    private void showStatus(String message) {
        statusLabel.setText("●  " + message);
        statusLabel.setToolTipText(message);
        statusLabel.setForeground(CYAN);
    }

    private static class TableState {
        boolean open;
        String customerName = "";
        String customerType = "";
        int people;
        int subtotal;
        int quantity;
    }

    private enum Type { COCKTAIL, HOOKAH }

    private static class Dot extends JComponent {
        private final Color color;
        Dot(Color color) {
            this.color = color;
            setPreferredSize(new Dimension(9, 9));
        }
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.fillOval(0, 0, 9, 9);
            g2.dispose();
        }
    }

    private static class Artwork extends JComponent {
        private final Type type;
        Artwork(Type type) {
            this.type = type;
        }
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);

            g2.setColor(new Color(28, 27, 40));
            g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 16, 16));
            if (type == Type.COCKTAIL) {
                paintCocktail(g2);
            } else {
                paintHookah(g2);
            }
            g2.dispose();
        }

        private void paintCocktail(Graphics2D g2) {
            int cx = getWidth() / 2;
            g2.setColor(new Color(235, 184, 93, 220));
            g2.fillPolygon(new int[]{cx - 24, cx + 24, cx + 10, cx - 10},
                    new int[]{23, 23, 66, 66}, 4);
            g2.setColor(new Color(244, 119, 104, 180));
            g2.fillOval(cx - 19, 23, 38, 10);
            g2.setStroke(new BasicStroke(3));
            g2.setColor(GOLD);
            g2.drawLine(cx, 66, cx, 82);
            g2.drawLine(cx - 16, 82, cx + 16, 82);
            g2.setStroke(new BasicStroke(2));
            g2.setColor(new Color(255, 255, 255, 180));
            g2.drawLine(cx + 15, 22, cx + 26, 8);
            g2.setColor(CORAL);
            g2.fillOval(cx + 22, 5, 10, 10);
        }

        private void paintHookah(Graphics2D g2) {
            int cx = getWidth() / 2;
            g2.setColor(new Color(119, 205, 211, 220));
            g2.fillOval(cx - 22, 12, 44, 18);
            g2.setColor(new Color(119, 205, 211, 180));
            g2.fillRoundRect(cx - 12, 29, 24, 38, 12, 12);
            g2.setColor(CYAN);
            g2.fillRoundRect(cx - 21, 64, 42, 10, 8, 8);
            g2.setStroke(new BasicStroke(3));
            g2.drawArc(cx + 1, 31, 30, 32, 270, 180);
            g2.setStroke(new BasicStroke(2));
            g2.setColor(GOLD);
            g2.drawLine(cx - 12, 69, cx - 31, 79);
        }
    }
}

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashSet;
import java.util.Set;

public class InventoryManagementSystem extends JFrame {

    private static final String DATA_FILE = "inventory_data.txt";
    private static final int LOW_STOCK_LIMIT = 5;
    private static final String NTFY_TOPIC = "pink-store-stock-alert-83921";

    private static final String USERNAME = "admin";
    private static final String PASSWORD = "1234";

    private final InventoryArray inventory = new InventoryArray();

    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Product / Supply", "Quantity", "Unit", "Category", "Status"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable table = new JTable(model);
    private final JTextField searchField = new JTextField(16);
    private final JLabel statusLabel = new JLabel("Ready");
    private final JLabel dateTimeLabel = new JLabel();

    private final JLabel totalValue = new JLabel("0");
    private final JLabel availableValue = new JLabel("0");
    private final JLabel lowStockValue = new JLabel("0");
    private final JLabel outOfStockValue = new JLabel("0");

    private JComboBox<String> categoryFilter;
    private int nextId = 1;

    public InventoryManagementSystem() {
        super("Inventory Management System");
        loadInventory();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1120, 700);
        setMinimumSize(new Dimension(900, 580));
        setLocationRelativeTo(null);

        showLoginPage();
    }

    // -------------------- LOGIN PAGE --------------------

    private void showLoginPage() {
        JPanel background = new JPanel(new GridBagLayout());
        background.setBackground(new Color(255, 241, 247));

        JPanel loginBox = new JPanel(new BorderLayout(0, 18));
        loginBox.setBackground(Color.WHITE);
        loginBox.setBorder(new EmptyBorder(32, 48, 32, 48));
        loginBox.setPreferredSize(new Dimension(440, 410));

        JLabel title = new JLabel("PINK STORE INVENTORY", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 25));
        title.setForeground(new Color(130, 45, 88));

        JLabel subtitle = new JLabel("Please log in to continue", SwingConstants.CENTER);
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 14));
        subtitle.setForeground(new Color(135, 91, 112));

        JPanel heading = new JPanel(new BorderLayout(0, 8));
        heading.setOpaque(false);
        heading.add(title, BorderLayout.NORTH);
        heading.add(subtitle, BorderLayout.CENTER);
        loginBox.add(heading, BorderLayout.NORTH);

        JPanel form = new JPanel();
        form.setOpaque(false);
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBorder(new EmptyBorder(12, 0, 0, 0));

        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        usernameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField usernameField = new JTextField();
        usernameField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        usernameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        usernameField.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        passwordLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPasswordField passwordField = new JPasswordField();
        passwordField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        passwordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        passwordField.setAlignmentX(Component.LEFT_ALIGNMENT);

        JCheckBox showPassword = new JCheckBox("Show password");
        showPassword.setOpaque(false);
        showPassword.setAlignmentX(Component.LEFT_ALIGNMENT);
        showPassword.addActionListener(e ->
                passwordField.setEchoChar(showPassword.isSelected() ? (char) 0 : '\u2022'));

        JLabel errorLabel = new JLabel(" ");
        errorLabel.setForeground(new Color(180, 35, 75));
        errorLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        form.add(usernameLabel);
        form.add(Box.createVerticalStrut(7));
        form.add(usernameField);
        form.add(Box.createVerticalStrut(16));

        // The original code provided ends here. Paste the remaining source
        // code below to complete the login page and the inventory system.
    }
}

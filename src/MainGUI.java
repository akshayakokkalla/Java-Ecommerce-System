import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Map;

public class MainGUI {

    private static Inventory inventory = new Inventory();
    private static LoginSystem loginSystem = new LoginSystem();
    private static Customer currentCustomer;

    public static void main(String[] args) {

        // Sample Products
        inventory.addItem(new Item("1", "Laptop", 60000, 5));
        inventory.addItem(new Item("2", "Phone", 30000, 10));
        inventory.addItem(new Item("3", "Headphones", 2000, 15));

        JFrame frame = new JFrame("E-Commerce System");
        frame.setSize(700, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        showLogin(frame);

        frame.setVisible(true);
    }

    // 🔐 LOGIN SCREEN
    private static void showLogin(JFrame frame) {

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));

        JTextField userField = new JTextField();
        JPasswordField passField = new JPasswordField();

        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Register");

        panel.add(new JLabel("Username:"));
        panel.add(userField);
        panel.add(new JLabel("Password:"));
        panel.add(passField);
        panel.add(loginBtn);
        panel.add(registerBtn);

        frame.setContentPane(panel);
        frame.revalidate();

        loginBtn.addActionListener(e -> {
            User user = loginSystem.login(userField.getText(),
                    new String(passField.getPassword()));

            if (user == null) {
                JOptionPane.showMessageDialog(frame, "Invalid login");
            } else if (user instanceof Admin) {
                showAdminPanel(frame, (Admin) user);
            } else {
                currentCustomer = (Customer) user;
                showCustomerPanel(frame);
            }
        });

        registerBtn.addActionListener(e -> {
            loginSystem.register(userField.getText(),
                    new String(passField.getPassword()));
            JOptionPane.showMessageDialog(frame, "Registered successfully!");
        });
    }

    // 🧑‍💼 ADMIN PANEL
    private static void showAdminPanel(JFrame frame, Admin admin) {

        JPanel panel = new JPanel(new BorderLayout());

        DefaultTableModel model = new DefaultTableModel(
                new String[]{"ID", "Name", "Price", "Stock"}, 0);
        JTable table = new JTable(model);

        refreshTable(model);

        JButton addBtn = new JButton("Add Product");
        JButton deleteBtn = new JButton("Delete Product");
        JButton logoutBtn = new JButton("Logout");

        JPanel bottom = new JPanel();
        bottom.add(addBtn);
        bottom.add(deleteBtn);
        bottom.add(logoutBtn);

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(bottom, BorderLayout.SOUTH);

        frame.setContentPane(panel);
        frame.revalidate();

        // Add product
        addBtn.addActionListener(e -> {
            String id = JOptionPane.showInputDialog("ID:");
            String name = JOptionPane.showInputDialog("Name:");
            double price = Double.parseDouble(JOptionPane.showInputDialog("Price:"));
            int stock = Integer.parseInt(JOptionPane.showInputDialog("Stock:"));

            inventory.addItem(new Item(id, name, price, stock));
            refreshTable(model);
        });

        // Delete product
        deleteBtn.addActionListener(e -> {
            String id = JOptionPane.showInputDialog("Enter ID:");
            inventory.updateStock(id, 0);
            refreshTable(model);
        });

        logoutBtn.addActionListener(e -> showLogin(frame));
    }

    // 🛒 CUSTOMER PANEL
    private static void showCustomerPanel(JFrame frame) {

        JPanel panel = new JPanel(new BorderLayout());

        DefaultTableModel model = new DefaultTableModel(
                new String[]{"ID", "Name", "Price", "Stock"}, 0);
        JTable table = new JTable(model);

        refreshTable(model);

        JButton addCart = new JButton("Add to Cart");
        JButton viewCart = new JButton("View Cart");
        JButton checkout = new JButton("Checkout");
        JButton logout = new JButton("Logout");

        JPanel bottom = new JPanel();
        bottom.add(addCart);
        bottom.add(viewCart);
        bottom.add(checkout);
        bottom.add(logout);

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(bottom, BorderLayout.SOUTH);

        frame.setContentPane(panel);
        frame.revalidate();

        // Add to cart
        addCart.addActionListener(e -> {
            String id = JOptionPane.showInputDialog("Enter Product ID:");
            int qty = Integer.parseInt(JOptionPane.showInputDialog("Quantity:"));

            Item item = inventory.getItemById(id);

            if (item != null && item.getQuantityInStock() >= qty) {
                currentCustomer.getCart().addItem(item, qty);
                inventory.updateStock(id, item.getQuantityInStock() - qty);
                refreshTable(model);
                JOptionPane.showMessageDialog(frame, "Added to cart");
            } else {
                JOptionPane.showMessageDialog(frame, "Invalid / Not enough stock");
            }
        });

        // View cart
        viewCart.addActionListener(e -> {
            StringBuilder sb = new StringBuilder();
            double total = 0;

            for (Map.Entry<Item, Integer> entry :
                    currentCustomer.getCart().getItems().entrySet()) {

                double cost = entry.getKey().getPrice() * entry.getValue();
                sb.append(entry.getKey().getName())
                  .append(" x ").append(entry.getValue())
                  .append(" = ₹").append(cost).append("\n");

                total += cost;
            }

            sb.append("\nTotal: ₹").append(total);

            JOptionPane.showMessageDialog(frame, sb.toString());
        });

        // Checkout
        checkout.addActionListener(e -> {
            Order order = new Order(currentCustomer,
                    currentCustomer.getCart().getItems());

            JOptionPane.showMessageDialog(frame, order.generate());
        });

        logout.addActionListener(e -> showLogin(frame));
    }

    // 🔄 REFRESH TABLE
    private static void refreshTable(DefaultTableModel model) {
        model.setRowCount(0);

        for (Item item : inventory.getAllItems()) {
            model.addRow(new Object[]{
                    item.getItemId(),
                    item.getName(),
                    item.getPrice(),
                    item.getQuantityInStock()
            });
        }
    }
}
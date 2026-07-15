import java.util.Scanner;

public class Admin extends User {
    public Admin(String username, String password) {
        super(username, password);
    }

    public void adminMenu(Inventory inventory, Scanner scanner) {
        while (true) {
            System.out.println("\n=== ADMIN PANEL ===");
            System.out.println("1. View Products");
            System.out.println("2. Add Product");
            System.out.println("3. Update Stock");
            System.out.println("4. Delete Product");
            System.out.println("5. Logout");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    for (Item item : inventory.getAllItems()) {
                        System.out.println(item.getItemId() + " - " + item.getName()
                                + " - ₹" + item.getPrice()
                                + " - Stock: " + item.getQuantityInStock());
                    }
                    break;

                case "2":
                    System.out.print("ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Price: ");
                    double price = Double.parseDouble(scanner.nextLine());
                    System.out.print("Stock: ");
                    int qty = Integer.parseInt(scanner.nextLine());

                    inventory.addItem(new Item(id, name, price, qty));
                    break;

                case "3":
                    System.out.print("Enter ID: ");
                    String updateId = scanner.nextLine();
                    System.out.print("New Stock: ");
                    int newQty = Integer.parseInt(scanner.nextLine());
                    inventory.updateStock(updateId, newQty);
                    break;

                case "4":
                    System.out.print("Enter ID to delete: ");
                    String delId = scanner.nextLine();
                    inventory.updateStock(delId, 0);
                    break;

                case "5":
                    return;
            }
        }
    }
}
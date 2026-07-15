import java.util.*;

public class MainApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Inventory inv = new Inventory();
        LoginSystem ls = new LoginSystem();
        OrderHistory history = new OrderHistory();

        inv.addItem(new Item("1", "Laptop", 60000, 5));
        inv.addItem(new Item("2", "Phone", 30000, 10));

        System.out.println("1. Login\n2. Register");
        String opt = sc.nextLine();

        if (opt.equals("2")) {
            System.out.print("Username: ");
            String u = sc.nextLine();
            System.out.print("Password: ");
            String p = sc.nextLine();
            ls.register(u, p);
        }

        System.out.print("Login Username: ");
        String u = sc.nextLine();
        System.out.print("Password: ");
        String p = sc.nextLine();

        User user = ls.login(u, p);

        if (user instanceof Admin) {
            ((Admin) user).adminMenu(inv, sc);
        } else if (user instanceof Customer) {

            Customer c = (Customer) user;

            while (true) {
                System.out.println("\n1.View 2.Add 3.Cart 4.Checkout 5.Exit");
                String ch = sc.nextLine();

                if (ch.equals("1")) {
                    for (Item i : inv.getAllItems())
                        System.out.println(i.getItemId()+" "+i.getName()+" ₹"+i.getPrice());
                }

                else if (ch.equals("2")) {
                    System.out.print("ID: ");
                    String id = sc.nextLine();
                    System.out.print("Qty: ");
                    int q = Integer.parseInt(sc.nextLine());

                    Item item = inv.getItemById(id);
                    if (item != null && item.getQuantityInStock() >= q) {
                        c.getCart().addItem(item, q);
                        inv.updateStock(id, item.getQuantityInStock() - q);
                    }
                }

                else if (ch.equals("3")) {
                    System.out.println("Total: ₹" + c.getCart().getTotal());
                }

                else if (ch.equals("4")) {
                    Order o = new Order(c, c.getCart().getItems());
                    System.out.println(o.generate());
                    history.add(o);
                }

                else return;
            }
        }
    }
}
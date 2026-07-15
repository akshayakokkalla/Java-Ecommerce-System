import java.util.*;

public class Order {
    private Customer customer;
    private Map<Item, Integer> items;
    private double gst = 18;

    public Order(Customer c, Map<Item, Integer> items) {
        this.customer = c;
        this.items = items;
    }

    public String generate() {
        StringBuilder sb = new StringBuilder();

        sb.append("\n===== ORDER =====\n");
        sb.append("Customer: ").append(customer.getUsername()).append("\n");

        double total = 0;

        for (Map.Entry<Item, Integer> e : items.entrySet()) {
            double cost = e.getKey().getPrice() * e.getValue();
            sb.append(e.getKey().getName())
              .append(" x ").append(e.getValue())
              .append(" = ₹").append(cost).append("\n");
            total += cost;
        }

        double gstAmt = total * 0.18;

        sb.append("Subtotal: ₹").append(total).append("\n");
        sb.append("GST: ₹").append(gstAmt).append("\n");
        sb.append("Total: ₹").append(total + gstAmt).append("\n");

        return sb.toString();
    }
}
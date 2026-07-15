import java.util.*;

public class OrderHistory {
    private List<Order> orders = new ArrayList<>();

    public void add(Order o) {
        orders.add(o);
    }

    public void show() {
        for (Order o : orders) {
            System.out.println(o.generate());
        }
    }
}
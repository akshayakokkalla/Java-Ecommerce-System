import java.util.*;

public class Inventory {
    private Map<String, Item> items = new HashMap<>();

    public void addItem(Item item) {
        items.put(item.getItemId(), item);
    }

    public Item getItemById(String id) {
        return items.get(id);
    }

    public Collection<Item> getAllItems() {
        return items.values();
    }

    public void updateStock(String id, int qty) {
        if (qty <= 0) {
            items.remove(id);
        } else {
            items.get(id).setQuantityInStock(qty);
        }
    }
}
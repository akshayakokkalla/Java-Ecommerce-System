import java.io.Serializable;

public class Item implements Serializable {
    private String itemId;
    private String name;
    private double price;
    private int quantity;

    public Item(String id, String name, double price, int qty) {
        this.itemId = id;
        this.name = name;
        this.price = price;
        this.quantity = qty;
    }

    public String getItemId() { return itemId; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantityInStock() { return quantity; }

    public void setQuantityInStock(int q) { this.quantity = q; }
}
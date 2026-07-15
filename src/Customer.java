public class Customer extends User {
    private Cart cart = new Cart();
    private String address;

    public Customer(String username, String password) {
        super(username, password);
    }

    public Cart getCart() {
        return cart;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAddress() {
        return address;
    }
}
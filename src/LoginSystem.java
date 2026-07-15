import java.util.*;

public class LoginSystem {
    private Map<String, User> users = new HashMap<>();

    public LoginSystem() {
        users.put("admin", new Admin("admin", "123"));
    }

    public void register(String u, String p) {
        users.put(u, new Customer(u, p));
    }

    public User login(String u, String p) {
        User user = users.get(u);
        if (user != null && user.authenticate(p)) return user;
        return null;
    }
}
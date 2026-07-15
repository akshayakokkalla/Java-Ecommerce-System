public abstract class User {
    protected String username;
    protected String password;

    public User(String u, String p) {
        username = u;
        password = p;
    }

    public String getUsername() {
        return username;
    }

    public boolean authenticate(String p) {
        return password.equals(p);
    }
}
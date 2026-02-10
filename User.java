package exammodel;

public class User {

    private String username;
    private String password;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public boolean login(String u, String p) {
        return username.equals(u) && password.equals(p);
    }

    public void updateProfile(String newUser, String newPass) {
        this.username = newUser;
        this.password = newPass;
    }

    public String getUsername() {
        return username;
    }
}

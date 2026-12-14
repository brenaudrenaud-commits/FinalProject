package Model;

//FLAG to see if admin,


public class User {

    public enum Role { ADMIN, BORROWER}

    private final int userId;
    private final String username;
    private final String passwordHash;
    private final Role role;
    private boolean isAdmin;

    public boolean getIsAdmin() {
        //check if admin
        if (role == Role.ADMIN){
            isAdmin = true;
        } else {
            isAdmin = false;
        }
        return isAdmin;
    }

    public void setAdmin(boolean admin) {
        isAdmin = admin;
    }

    public User(int userId, String username, String passwordHash, String role) {
        this.userId = userId;
        this.username = username;
        this.passwordHash = passwordHash;
        this.role = Role.valueOf(role);
    }

    public int getUserId() { return userId; }
    public String getUsername() { return username; }
    public String getPasswordHash() { return passwordHash; }
    public Role getRole() { return role; }
}

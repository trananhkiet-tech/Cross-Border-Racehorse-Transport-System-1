package dto;
public class User {
    private String userId; private int password; private String fullName; private int role;
    public User() {}
    public User(String userId, int password, String fullName, int role) {
        this.userId = userId; this.password = password; this.fullName = fullName; this.role = role;
    }
    public String getUserId() { return userId; } public void setUserId(String v) { userId = v; }
    public int getPassword() { return password; } public void setPassword(int v) { password = v; }
    public String getFullName() { return fullName; } public void setFullName(String v) { fullName = v; }
    public int getRole() { return role; } public void setRole(int v) { role = v; }
}

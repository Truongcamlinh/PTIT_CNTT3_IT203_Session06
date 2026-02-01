public class User {
    private String id;
    private String username;
    private String password;
    private String email;
    public User(String id, String username, String password, String email) {
        this.id = id;
        this.username = username;
        setPassword(password);
        setEmail(email);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        if (password == null || password.trim().isEmpty()) {
            System.out.println("Lỗi: Password không được để trống!");
            this.password = "default123";
        } else if (password.length() < 6) {
            System.out.println("Cảnh báo: Password nên có ít nhất 6 ký tự!");
            this.password = password;
        } else {
            this.password = password;
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || !isValidEmail(email)) {
            System.out.println("Lỗi: Email không hợp lệ! Email phải chứa '@' và '.'");
            this.email = "unknown@example.com";
        } else {
            this.email = email;
        }
    }

    private boolean isValidEmail(String email) {
        if (!email.contains("@")) {
            return false;
        }
        int atIndex = email.indexOf("@");
        int dotIndex = email.lastIndexOf(".");
        return atIndex > 0 && dotIndex > atIndex && dotIndex < email.length() - 1;
    }

    public void displayInfo() {
        System.out.println("      THÔNG TIN NGƯỜI DÙNG          ");
        System.out.printf("ID       : %-24s %n", id);
        System.out.printf("Username : %-24s %n", username);
        System.out.printf("Password : %-24s %n", maskPassword(password));
        System.out.printf("Email    : %-24s %n", email);
    }

    private String maskPassword(String password) {
        if (password == null || password.isEmpty()) {
            return "****";
        }
        return "*".repeat(password.length());
    }

    public void displayBrief() {
        System.out.printf("%-10s | %-15s | %-25s%n", id, username, email);
    }

    public boolean changePassword(String oldPassword, String newPassword) {
        if (this.password.equals(oldPassword)) {
            setPassword(newPassword);
            System.out.println("Đổi password thành công!");
            return true;
        } else {
            System.out.println("Lỗi: Password cũ không đúng!");
            return false;
        }
    }

    public static void main(String[] args) {
        User user1 = new User("U001", "nguyenvana", "password123", "nguyenvana@gmail.com");
        user1.displayInfo();
        System.out.println();

        User user2 = new User("U002", "tranthib", "mypass456", "tranthib.email.com");
        user2.displayInfo();
        System.out.println();

        User user3 = new User("U003", "levanc", "", "levanc@yahoo.com");
        user3.displayInfo();
        System.out.println();

        User user4 = new User("U004", "phamthid", "123", "phamthid@outlook.com");
        user4.displayInfo();
        System.out.println();

        User user5 = new User("U005", "hoangvane", "secure789", "hoangvane@gmail.com");
        System.out.println("Email ban đầu:");
        user5.displayInfo();

        user5.setEmail("invalid-email");

        user5.setEmail("newemail@company.vn");
        user5.displayInfo();
        System.out.println();

        User user6 = new User("U006", "vuthif", "oldpass123", "vuthif@gmail.com");
        user6.changePassword("wrongpass", "newpass456");

        user6.changePassword("oldpass123", "newpass456");
        System.out.println();

    }
}

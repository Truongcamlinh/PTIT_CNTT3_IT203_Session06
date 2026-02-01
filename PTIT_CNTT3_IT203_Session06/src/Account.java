public class Account {
    private String username;
    private String password;
    private String email;

    public Account(String username, String password, String email) {
        this.username = username;
        this.password = password;
        this.email = email;
    }

    public void doiMatKhau(String matKhauMoi) {
        this.password = matKhauMoi;
    }

    public void hienThiThongTin() {
        System.out.println("Username: " + username);
        System.out.println("Email: " + email);
        System.out.println("Password: ******");
        System.out.println();
    }

    public static void main(String[] args) {
        Account acc = new Account("CLinh", "123456", "khan@example.com");
        acc.hienThiThongTin();
        acc.doiMatKhau("abcdef");
        acc.hienThiThongTin();
    }
}

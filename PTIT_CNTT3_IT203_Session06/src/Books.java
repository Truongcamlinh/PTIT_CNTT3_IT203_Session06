public class Books {
    private String id;
    private String title;
    private String author;
    private double price;

    public Books(String id, String title, String author, double price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public void displayInfo() {
        System.out.println("=== Thông tin sách ===");
        System.out.println("Mã sách: " + this.id);
        System.out.println("Tên sách: " + this.title);
        System.out.println("Tác giả: " + this.author);
        System.out.printf("Giá: %.2f VNĐ%n", this.price);
        System.out.println("======================");
    }

static void main(String[] args) {
        System.out.println("*** Bài tập 5: Sử dụng 'this' để quản lý dữ liệu đối tượng ***\n");

        Books book1 = new Books("B001", "Lập trình Java cơ bản", "Nguyễn Văn A", 150000);
        Books book2 = new Books("B002", "Cấu trúc dữ liệu và giải thuật", "Trần Thị B", 200000);
        Books book3 = new Books("B003", "Design Patterns in Java", "John Doe", 350000);

        book1.displayInfo();
        System.out.println();
        book2.displayInfo();
        System.out.println();
        book3.displayInfo();

        System.out.println("\n*** Giải thích ***");
        System.out.println("- 'this.id' trỏ đến thuộc tính instance của đối tượng hiện tại");
        System.out.println("- 'id' (không có this) trỏ đến tham số của constructor");
        System.out.println("- 'this' đại diện cho đối tượng hiện tại đang được tạo/sử dụng");
    }
}

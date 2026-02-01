public class Employee {
    private String id;
    private String name;
    private double salary;

    public Employee() {
        this.id = "N/A";
        this.name = "Unknown";
        this.salary = 0.0;
    }

    public Employee(String id, String name) {
        this.id = id;
        this.name = name;
        this.salary = 0.0;
    }

    public Employee(String id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public void displayInfo() {
        System.out.printf("Employee[id=%s, name=%s, salary=%.2f]%n", id, name, salary);
    }

    static void main(String[] args) {
        Employee e1 = new Employee();
        Employee e2 = new Employee("E001", "Alice");
        Employee e3 = new Employee("E002", "Bob", 5000.0);

        e1.displayInfo();
        e2.displayInfo();
        e3.displayInfo();
    }
}

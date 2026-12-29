class Employee {
    private int id;
    private String name;
    protected double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

public class ConstructorAccessSpecifiers {
    public static void main(String[] args) {
        Employee employee = new Employee(101, "Kumar", 25000);
        employee.display();
    }
}
class Student {
    static String college = "Anna University";
    static int studentCount = 0;
    int rollNo;
    String name;

    Student(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
        studentCount++;
    }

    void display() {
        System.out.println(rollNo + " - " + name + " - " + college);
    }

    static void showCount() {
        System.out.println("Total students: " + studentCount);
    }
}

public class StudentStatic {
    public static void main(String[] args) {
        Student s1 = new Student(101, "Arun");
        Student s2 = new Student(102, "Bala");
        s1.display();
        s2.display();
        Student.showCount();
    }
}
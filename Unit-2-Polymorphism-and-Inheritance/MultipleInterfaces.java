interface Sports {
    void play();
}

interface Academics {
    void study();
}

class StudentActivity implements Sports, Academics {
    public void play() {
        System.out.println("Student is playing football.");
    }

    public void study() {
        System.out.println("Student is studying Java.");
    }
}

public class MultipleInterfaces {
    public static void main(String[] args) {
        StudentActivity student = new StudentActivity();
        student.play();
        student.study();
    }
}
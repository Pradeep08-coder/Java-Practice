public class AssertionsDemo {
    static void validateMark(int mark) {
        assert mark >= 0 && mark <= 100 : "Mark must be between 0 and 100";
        System.out.println("Valid mark: " + mark);
    }

    public static void main(String[] args) {
        int mark = 85;
        validateMark(mark);
    }
}

// Run with assertions enabled:
// java -ea AssertionsDemo
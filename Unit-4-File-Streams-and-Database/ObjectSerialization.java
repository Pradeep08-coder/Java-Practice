import java.io.*;

class StudentRecord implements Serializable {
    private static final long serialVersionUID = 1L;
    int id;
    String name;

    StudentRecord(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class ObjectSerialization {
    public static void main(String[] args) {
        String file = "student.ser";

        try (ObjectOutputStream out =
                 new ObjectOutputStream(new FileOutputStream(file))) {
            out.writeObject(new StudentRecord(101, "Anu"));
            System.out.println("Object serialized.");
        } catch (IOException e) {
            System.out.println("Serialization error: " + e.getMessage());
        }

        try (ObjectInputStream in =
                 new ObjectInputStream(new FileInputStream(file))) {
            StudentRecord student = (StudentRecord) in.readObject();
            System.out.println(student.id + " - " + student.name);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Deserialization error: " + e.getMessage());
        }
    }
}
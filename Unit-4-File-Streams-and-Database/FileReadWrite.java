import java.io.*;

public class FileReadWrite {
    public static void main(String[] args) {
        String fileName = "java-notes.txt";

        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write("Java File Handling\n");
            writer.write("Writing and reading files using Java.");
            System.out.println("File written successfully.");
        } catch (IOException e) {
            System.out.println("Write error: " + e.getMessage());
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            System.out.println("File contents:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Read error: " + e.getMessage());
        }
    }
}
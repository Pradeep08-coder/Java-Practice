# Java Practice

Java programming practical programs based on the Anna University **CS23304 – Java Programming** syllabus.

## Repository Structure

| Unit | Topics | Programs |
|---|---|---|
| Unit I | Introduction to Java | Hello World, arrays, String and Date-Time API, static members |
| Unit II | Polymorphism and Inheritance | Method overloading, inheritance, overriding, abstract classes and interfaces |
| Unit III | Exception Handling and Multithreading | User-defined exception, synchronization, wrapper classes, autoboxing and unboxing |
| Unit IV | File Streams and Database | File I/O, generics, collections and lambda expressions |
| Unit V | Web Development and Frameworks | Swing event handling and JDBC connectivity |

## Requirements

- JDK (Java Development Kit)
- Any Java IDE such as VS Code, Eclipse or IntelliJ IDEA
- MySQL Server and MySQL Connector/J for the JDBC program

## Compile and Run

Open a terminal in the folder containing the Java file:

```bash
javac HelloWorld.java
java HelloWorld
```

For a file in another unit, first move into that unit's folder and use its public class name.

## JDBC Setup

1. Create a MySQL database named `college`.
2. Create a `students` table with `id` and `name` columns.
3. Update the URL, username and password in `JDBCConnectivity.java`.
4. Add MySQL Connector/J to the project classpath before compiling and running.

## Notes

- Each program is an independent Java example.
- The JDBC example requires a configured MySQL database and Connector/J driver.
- The Swing example requires a desktop environment.
- Servlet and Spring Boot applications need a separate web-project structure and dependencies; they are not standalone single-file examples.

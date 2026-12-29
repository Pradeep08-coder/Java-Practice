# Java Practice

Java programming practical programs based on the Anna University **CS23304 – Java Programming** syllabus.

This repository contains **35 Java program files** arranged unit-wise.

## Repository Structure

| Unit | Topics | Programs |
|---|---|---:|
| Unit I | Introduction to Java | 8 |
| Unit II | Polymorphism and Inheritance | 7 |
| Unit III | Exception Handling and Multithreading | 7 |
| Unit IV | File Streams and Database | 7 |
| Unit V | Web Development and Frameworks | 6 |
| **Total** | | **35** |

## Unit I – Introduction to Java

- Hello World
- Array statistics and two-dimensional arrays
- String, StringBuilder and Date-Time API
- Static members and constructors
- Access specifiers, operators and control flow

## Unit II – Polymorphism and Inheritance

- Method overloading
- Inheritance and method overriding
- Abstract classes and interfaces
- Multiple interfaces
- Inner and static nested classes
- instanceof, upcasting and downcasting
- final classes, methods and variables

## Unit III – Exception Handling and Multithreading

- Built-in and user-defined exceptions
- Assertions
- Thread priorities
- Synchronization
- Deadlock prevention
- Wrapper classes, autoboxing and unboxing

## Unit IV – File Streams and Database

- File reading and writing
- Object serialization and deserialization
- Generic classes and generic methods
- Collections: List, Set and Map
- Lambda expressions and functional interfaces
- Java Streams API

## Unit V – Web Development and Frameworks

- AWT components
- Event handling with anonymous classes
- Adapter classes
- Swing event handling
- Java Servlet
- JDBC connectivity
- Spring Boot REST controller

## Requirements

- JDK (Java Development Kit)
- Java IDE or editor such as VS Code, Eclipse or IntelliJ IDEA
- MySQL Server and MySQL Connector/J for JDBC
- Jakarta Servlet API and a compatible servlet container for the Servlet example
- Spring Boot project with the `spring-boot-starter-web` dependency for the Spring Boot example

## Compile and Run a Standalone Program

Open a terminal in the folder containing the Java file:

```bash
javac HelloWorld.java
java HelloWorld
```

Use the public class name of the selected file when compiling and running another program. Programs using external libraries need the relevant dependencies on the classpath or in their project configuration.

## JDBC Setup

1. Create a MySQL database named `college`.
2. Create a `students` table with `id` and `name` columns.
3. Update the URL, username and password in `JDBCConnectivity.java`.
4. Add MySQL Connector/J to the project classpath before compiling and running.

## Notes

- Each source file is an independent example unless its comments specify external setup.
- The Swing and AWT examples require a desktop environment.
- The JDBC example requires a configured MySQL database and Connector/J driver.
- The Servlet example requires a Jakarta Servlet API dependency and compatible servlet container.
- The Spring Boot example requires a Spring Boot project and web starter dependency.
- These files are practical learning examples; web-framework examples need their respective project setup and are not standalone programs.

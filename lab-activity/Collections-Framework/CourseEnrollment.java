import java.util.*;
public class CourseEnrollment  {
    public static void main(String[] args)  {
        Map<String, TreeSet<String>> courses = new TreeMap<>();
        enroll(courses, "Java", "Asha");
        enroll(courses, "Java", "Ravi");
        enroll(courses, "DBMS", "Asha");
        enroll(courses, "Java", "Asha");
        // duplicate is ignored by TreeSet courses.get("Java").remove("Ravi");
        // drop Ravi from Java System.out.println("Course enrollments: " + courses);
        for (String course : courses.keySet()) System.out.println(course + ": " + courses.get(course));
        String student = "Asha";
        List<String> taken = new ArrayList<>();
        courses.forEach((course, students) ->  {
            if (students.contains(student)) taken.add(course);
        });
        System.out.println(student + " takes: " + taken);
        Set<String> allStudents = new TreeSet<>();
        courses.values().forEach(allStudents::addAll);
        System.out.println("All students alphabetically: " + allStudents);
    }
    static void enroll(Map<String, TreeSet<String>> map, String course, String student)  {
        map.computeIfAbsent(course, key -> new TreeSet<>()).add(student);
    }
}

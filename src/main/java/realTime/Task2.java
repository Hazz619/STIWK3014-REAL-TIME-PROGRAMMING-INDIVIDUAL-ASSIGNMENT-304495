package realTime;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class Task2 {
    public static void main(String[] args) {
        Set<String> courses = ConcurrentHashMap.newKeySet();
        courses.add("STIWK3014");
        courses.add("STIA2024");
        courses.add("STIA1123");
        courses.add("STQM1203");
        courses.add("SADN1033");

        System.out.println("Duplicate STIWK3014 added: " + courses.add("STIWK3014"));
        System.out.println("Duplicate STIA2024 added: " + courses.add("STIA2024"));

        System.out.println("Unique course codes:");
        for (String course : courses) {
            System.out.println(course);
        }

        System.out.println("Total unique courses: " + courses.size());
        System.out.println("STIWK3014 exists: " + courses.contains("STIWK3014"));
        System.out.println("SADN1033 removed: " + courses.remove("SADN1033"));
        System.out.println("Remaining courses: " + courses);
        System.out.println("Total remaining courses: " + courses.size());
    }
}

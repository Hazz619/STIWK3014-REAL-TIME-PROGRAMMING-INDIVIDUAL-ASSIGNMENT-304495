package realTime;

import java.util.concurrent.CopyOnWriteArrayList;

public class Task1 {
    public static void main(String[] args) {
        CopyOnWriteArrayList<String> registrations = new CopyOnWriteArrayList<>();
        String[] courses = {"STIWK3014", "STIA2024", "STIA1123", "STQM1203", "SADN1033"};

        for (int i = 0; i < 50; i++) {
            registrations.add(courses[i % courses.length]);
        }

        System.out.println("Course registration requests:");
        for (int i = 0; i < registrations.size(); i++) {
            System.out.println("Request " + (i + 1) + ": " + registrations.get(i));
        }

        System.out.println("Total registration requests: " + registrations.size());
        System.out.println("STIWK3014 exists: " + registrations.contains("STIWK3014"));
        System.out.println("Registration at index 10: " + registrations.get(10));
    }
}

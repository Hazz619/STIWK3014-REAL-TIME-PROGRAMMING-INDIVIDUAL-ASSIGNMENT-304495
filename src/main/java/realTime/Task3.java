package realTime;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Task3 {
    public static ConcurrentHashMap<String, String> createRegistrations() {
        ConcurrentHashMap<String, String> registrations = new ConcurrentHashMap<>();
        String[] courses = {"STIWK3014", "STIA2024", "STIA1123", "STQM1203", "SADN1033"};

        for (int i = 0; i < 50; i++) {
            registrations.put(String.valueOf(304001 + i), courses[i % courses.length]);
        }

        return registrations;
    }

    public static void main(String[] args) {
        ConcurrentHashMap<String, String> registrations = createRegistrations();

        System.out.println("Total registrations added: " + registrations.size());
        System.out.println("Course for student 304001: " + registrations.get("304001"));

        registrations.replace("304001", "STIA2024");
        System.out.println("Updated course for student 304001: " + registrations.get("304001"));
        System.out.println("Student 304010 exists: " + registrations.containsKey("304010"));
        System.out.println("Removed course for student 304050: " + registrations.remove("304050"));

        System.out.println("All remaining registrations:");
        for (Map.Entry<String, String> registration : registrations.entrySet()) {
            System.out.println(registration.getKey() + " - " + registration.getValue());
        }
    }
}

package realTime;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class Task5 {
    public static void main(String[] args) {
        ConcurrentHashMap<String, String> registrations = Task3.createRegistrations();
        ConcurrentHashMap<String, Long> courseCounts = new ConcurrentHashMap<>();
        Set<String> courses = new HashSet<>(registrations.values());

        registrations.entrySet().parallelStream().forEach(registration ->
                System.out.println(Thread.currentThread().getName() + " processing "
                        + registration.getKey() + " - " + registration.getValue()));

        courses.forEach(course -> {
            long count = registrations.values().parallelStream()
                    .filter(registeredCourse -> registeredCourse.equals(course))
                    .count();
            courseCounts.put(course, count);
            System.out.println(course + ": " + count + " students");
        });

        long highestCount = courseCounts.values().stream().mapToLong(Long::longValue).max().orElse(0);
        System.out.println("Most popular course(s):");
        courseCounts.entrySet().stream()
                .filter(entry -> entry.getValue() == highestCount)
                .forEach(entry -> System.out.println(entry.getKey() + ": " + entry.getValue() + " students"));
    }
}

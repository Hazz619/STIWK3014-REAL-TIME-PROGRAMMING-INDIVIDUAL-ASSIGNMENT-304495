package realTime;

import java.util.concurrent.ConcurrentLinkedQueue;

public class Task4 {
    public static void main(String[] args) {
        ConcurrentLinkedQueue<String> requests = new ConcurrentLinkedQueue<>();
        requests.offer("304001 - Register STIWK3014");
        requests.offer("304002 - Register STIA2024");
        requests.offer("304003 - Register STIA1123");
        requests.offer("304004 - Register STQM1203");
        requests.offer("304005 - Register SADN1033");

        System.out.println("First request waiting: " + requests.peek());

        while (!requests.isEmpty()) {
            System.out.println("Processing: " + requests.poll());
        }

        System.out.println("Queue is empty: " + requests.isEmpty());
    }
}

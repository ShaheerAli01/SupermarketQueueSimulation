import java.util.LinkedList;
import java.util.Queue;

public class PersonQueue {
    Queue<Person> queue = new LinkedList<>();
    int totalTime = 0; 
    
    public void enqueue(Person p, int currentTime) {
        p.departureTime = Math.max(currentTime, totalTime) + p.processingTime;
        totalTime = p.departureTime; 
        queue.add(p);
    }

    public Person dequeue() {
        return queue.poll();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public int size() {
        return queue.size();
    }
}

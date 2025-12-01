import java.util.PriorityQueue;

public class EventPQueue {
    PriorityQueue<Event> pq = new PriorityQueue<>();

    public void enqueue(Event e) {
        pq.add(e);
    }

    public Event dequeue() {
        return pq.poll();
    }

    public boolean isEmpty() {
        return pq.isEmpty();
    }
}

public class Event implements Comparable<Event> {
    String type; 
    int time;   
    int param;   

    public Event(String type, int time, int param) {
        this.type = type;
        this.time = time;
        this.param = param;
    }

    @Override
    public int compareTo(Event other) {
        return this.time - other.time;
    }
}

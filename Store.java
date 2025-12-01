public class Store {
    PersonQueue[] mypq;
    EventPQueue myeq;
    int numberOfQueues;
    int totalDelay = 0;

    public Store(int numberOfQueues) {
        this.numberOfQueues = numberOfQueues;
        mypq = new PersonQueue[numberOfQueues];
        for (int i = 0; i < numberOfQueues; i++) {
            mypq[i] = new PersonQueue();
        }
        myeq = new EventPQueue();
    }

    public int findShortestQueue() {
        int minIndex = 0;
        int minSize = mypq[0].size();
        for (int i = 1; i < numberOfQueues; i++) {
            if (mypq[i].size() < minSize) {
                minIndex = i;
                minSize = mypq[i].size();
            } else if (mypq[i].size() == minSize) {
                minIndex = Math.min(minIndex, i);
            }
        }
        return minIndex;
    }


    public void addPerson(Person p, int currentTime) {
        int queueIndex = findShortestQueue();
        PersonQueue pq = mypq[queueIndex];

        int delay = pq.isEmpty() ? 0 : Math.max(0, pq.totalTime - currentTime);
        totalDelay += delay;

        pq.enqueue(p, currentTime);

        System.out.println(currentTime + " Customer Arrives (processing time " + p.processingTime + ") – Customer Joins Queue " + (queueIndex + 1));

        myeq.enqueue(new Event("departure", p.departureTime, queueIndex));
    }

    public void processDeparture(Event e) {
        PersonQueue pq = mypq[e.param];
        pq.dequeue();
        System.out.println(e.time + " Customer Departs Queue " + (e.param + 1));
    }
}

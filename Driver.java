import java.util.Random;
import java.util.Scanner;

public class Driver {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Random rand = new Random ();
		
		System.out.println("Welcome to Job Simulator");

        System.out.println("How many queues do you want to simulate?");
        int numQueues = sc.nextInt();

        System.out.println("How many customers do you want to simulate?");
        int numCustomers = sc.nextInt();

        System.out.println("What is the minimum time between job arrivals?");
        int minArrival = sc.nextInt();

        System.out.println("What is the maximum time between job arrivals?");
        int maxArrival = sc.nextInt();

        System.out.println("What is the minimum processing time for a job?");
        int minProcessing = sc.nextInt();

        System.out.println("What is the maximum processing time for a job?");
        int maxProcessing = sc.nextInt();

        Store store = new Store(numQueues);

        int currentTime = 0;

        for (int i = 0; i < numCustomers; i++) {
            int processingTime = rand.nextInt(maxProcessing - minProcessing + 1) + minProcessing;
            store.myeq.enqueue(new Event("arrival", currentTime, processingTime));
            int nextArrival = rand.nextInt(maxArrival - minArrival + 1) + minArrival;
            currentTime += nextArrival;
        }

        System.out.println("Time Activity");

        while (!store.myeq.isEmpty()) {
            Event e = store.myeq.dequeue();
            if (e.type.equals("arrival")) {
                store.addPerson(new Person(e.time, e.param), e.time);
            } else if (e.type.equals("departure")) {
                store.processDeparture(e);
            }
        }

        System.out.println("Total Delay: " + store.totalDelay);
        sc.close();
    }
}

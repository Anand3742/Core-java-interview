package collection.Queue;

import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

public class QueueAddOffer {

	public static void main(String[] args) {

		Queue q = new ArrayBlockingQueue(3);

		// Using add()
		q.add(10);
		q.add(20);
		q.add(30);
		

		System.out.println("Using add(): " + q);

		// Fourth element
		// q.add(40); // IllegalStateException

		// Using offer()
		System.out.println("Offer result: " + q.offer(40));

		System.out.println("Final Queue: " + q);

	}
}

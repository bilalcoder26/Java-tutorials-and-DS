package collection.PriorityQueue;

import java.util.PriorityQueue;

public class PriorityQueueCustomComparator {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> b-a);
        pq.add(67);
        pq.add(90);
        pq.add(12);
        pq.add(1);
        pq.add(-3);
        pq.add(7);
        System.out.println("priorityCustomComparator --> " + pq);

        while (!pq.isEmpty()) {
            System.out.println(pq.poll());
        }
    }
}

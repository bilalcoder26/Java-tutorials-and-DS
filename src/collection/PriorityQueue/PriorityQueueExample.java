package collection.PriorityQueue;

import java.util.PriorityQueue;

public class PriorityQueueExample {
    public static void main(String[] args) {
        PriorityQueue<Integer>pq = new PriorityQueue<>();
        // add element not in order
        pq.add(20);
        pq.add(50);
        pq.add(90);
        pq.add(10);
        pq.add(1);
        pq.add(66);
        System.out.println("queue : " + pq);
        // Remove elements - comes out in sorted order (smallest first)
        while (!pq.isEmpty()) {
             System.out.print(pq.poll() + " ");  //
         }

        //Example with strings (alphabetical order):**
        PriorityQueue<String>pqStr = new PriorityQueue<>();
        pqStr.add("Apple");
        pqStr.add("kiwi");
        pqStr.add("orange");
        pqStr.add("Banana");
        pqStr.add("waterMelon");
        System.out.println("pqstr --> " + pqStr);

        while (!pqStr.isEmpty()) {
            System.out.print(pqStr.poll() + " ");  //
        }
    }
}

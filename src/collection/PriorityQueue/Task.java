package collection.PriorityQueue;

import java.util.PriorityQueue;

public class Task implements Comparable<Task>{
    String name;
    int priority;
    Task(String name, int priority){
        this.name = name;
        this.priority = priority;
    }
    @Override
    public int compareTo(Task other) {
        return this.priority - other.priority;  // lower number = higher priority
    }

     public String toString() {
         return name + "(" + priority + ")";
     }

    public static void main(String[] args) {
        PriorityQueue<Task> taskQueue = new PriorityQueue<>();
        taskQueue.add(new Task("Email", 3));
        taskQueue.add(new Task("Report", 1));
        taskQueue.add(new Task("Backup", 2));

        while(!taskQueue.isEmpty()){
            System.out.print(taskQueue.poll() + " ");  // Report(1) Backup(2) Email(3)
        }

    }
}

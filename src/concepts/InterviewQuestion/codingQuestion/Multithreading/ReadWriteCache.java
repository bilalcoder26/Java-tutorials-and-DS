package concepts.InterviewQuestion.codingQuestion.Multithreading;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteCache {
    private final Map<String,String > cache = new HashMap<>();
    private final ReadWriteLock lock = new ReentrantReadWriteLock();
    private final Lock readLock = lock.readLock();
    private final Lock writeLock = lock.writeLock();

    //Read operation
    public String get(String key){
        readLock.lock(); // acquire read lock
        try{
            return cache.get(key);
        }finally {
            readLock.unlock();// release write lock
        }
    }

    // write operation
    public void put(String key, String value){
        writeLock.lock();// acquire write lock
        try{
            cache.put(key, value);
        }finally {
            writeLock.unlock();// release write lock
        }
    }

    public static void main(String[] args) {
        ReadWriteCache cache = new ReadWriteCache();

        // writer Thread
        Runnable writer =() -> {
            System.out.println("writing data...");
            cache.put("key1","value1");
            System.out.println("write complete");
        };

        //Reader Thread

        Runnable reader = () -> {
            System.out.println(Thread.currentThread().getName() + " Reading : " + cache.get("key1"));
        };

        //start Threads
        new Thread(writer).start();
        for(int i=0;i<3;i++){
            new Thread(reader, "Reader- " + i).start();
        }
    }
}

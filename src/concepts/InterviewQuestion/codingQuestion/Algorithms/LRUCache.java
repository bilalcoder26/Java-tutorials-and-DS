package concepts.InterviewQuestion.codingQuestion.Algorithms;
//21. **LRU Cache:** Implement a Least Recently Used (LRU) cache using `LinkedHashMap`.

import java.util.LinkedHashMap;
import java.util.Map;

//LRU cache class
public class LRUCache<K,V>extends LinkedHashMap<K,V> {
    private int capacity;

    //constructor
    public LRUCache(int capacity){

        //Super(initial capacity, loadFactor, accessOrder)
        // accessOrder = true -> maintain LRU order
        super(capacity,0.75f,true);
        this.capacity = capacity;
    }
    //This method is automatically called after every put()
    @Override
    protected boolean removeEldestEntry(Map.Entry<K,V> eldest){
        // return true --> remove eldest(least recently used)
        return size() >capacity;
    }
    //optional:custom get method (for clarity)
    public V getValue(K key){
        return super.getOrDefault(key,null);
    }

    //optional : custom put method
    public void putValue(K key, V value){
        super.put(key,value);
    }
}

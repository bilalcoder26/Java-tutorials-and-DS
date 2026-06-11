package concepts.InterviewQuestion.codingQuestion.Multithreading;
// **Thread-Safe Singleton:** Write a double-checked locking Singleton pattern
//    that is safe from reflection and serialization.

import java.io.Serializable;

public class Singleton implements Serializable {

    private static final long serialVersionUID = 1L;

    //Volatile is must(important)
    private static volatile Singleton instance;

    //private constructor
    private Singleton(){
        // protect against refelction
        if(instance != null){
            throw new RuntimeException("Use getInstance() method");
        }
    }
    public static Singleton getInstance(){
        if(instance == null){ // first check (no locking)
            synchronized (Singleton.class){
                if(instance == null){// second check (inside lock)
                    instance = new Singleton();

                }
            }

        }
        return  instance;

    }
    // prevent serialization breaking singleton
    protected Object readResolve(){
        return getInstance();
    }
}

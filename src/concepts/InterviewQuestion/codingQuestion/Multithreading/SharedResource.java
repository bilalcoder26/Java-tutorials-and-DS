package concepts.InterviewQuestion.codingQuestion.Multithreading;

// **Producer-Consumer:** Implement a classic Producer-Consumer problem using `BlockingQueue`.
public class SharedResource {
    //shared data
    private int data;

    // flag to check if data is available
    private boolean hasData = false;

    public synchronized void produce(int value) throws InterruptedException {
        while(hasData){
            wait();
            // if data already present , wait
        }
        data = value;
        System.out.println("Produced: " + value);
        //mark data as available
        hasData = true;

        // wake up consumer
        notify();
    }

    public synchronized void consumer(int value) throws InterruptedException {
        while(!hasData){
            wait();
            // wait if no data
        }
        data = value;
        System.out.println("Consumed: " + value);
        //mark data as consumed
        hasData = false;

        // wake up producer
        notify();
    }

    public static void main(String[] args) {
        SharedResource resource = new SharedResource();

        Thread producer = new Thread(()->{
            try{
                for(int i=1;i<=5;i++){
                    resource.produce(i);
                }

            }catch (Exception e){

            }
        });

        Thread consumer = new Thread(()->{
            try{
                for(int i=1;i<=5;i++){
                    resource.consumer(i);
                }

            }catch (Exception e){

            }
        });
        producer.start();
        consumer.start();
    }
}

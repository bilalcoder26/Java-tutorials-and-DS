package concepts.MultiThreading.SharedBuffer;


class Producer extends Thread {
    private SharedBuffer buffer;

    public Producer(SharedBuffer buffer) {
        this.buffer = buffer;
    }

    public void run() {
        for (int i = 1; i <= 10; i++) {
            try {
                buffer.produce(i);
                Thread.sleep(500);  // Simulate production time
            } catch (InterruptedException e) {}
        }
    }
}

package concepts.MultiThreading.SharedBuffer;


class Consumer extends Thread {
    private SharedBuffer buffer;

    public Consumer(SharedBuffer buffer) {
        this.buffer = buffer;
    }

    public void run() {
        for (int i = 1; i <= 10; i++) {
            try {
                buffer.consume();
                Thread.sleep(1000);  // Simulate consumption time
            } catch (InterruptedException e) {}
        }
    }
}

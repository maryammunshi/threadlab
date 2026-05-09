import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

public class CarQueue {

    private Queue<Integer> queue;
    private Random random;

    public CarQueue() {
        queue = new LinkedList<>();
        random = new Random();

        for (int i = 0; i < 6; i++) {
            queue.add(random.nextInt(4));
        }
    }

    public void addToQueue() {
        class AddRunnable implements Runnable {
            public void run() {
                try {
                    while (true) {
                        synchronized (queue) {
                            queue.add(random.nextInt(4));
                            queue.notifyAll();
                        }
                        Thread.sleep(500);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        Runnable r = new AddRunnable();
        Thread t = new Thread(r);
        t.setDaemon(true);
        t.start();
    }

    public Integer deleteQueue() {
        synchronized (queue) {
            while (queue.isEmpty()) {
                try {
                    queue.wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            return queue.remove();
        }
    }
}

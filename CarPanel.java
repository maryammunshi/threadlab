import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JComponent;

public class CarPanel extends JComponent {

    private Car car1;
    private int x, y, delay;
    private CarQueue carQueue;
    private int direction;

    private static final int CAR_WIDTH  = 60;
    private static final int CAR_HEIGHT = 30;
    private static final int STEP       = 10;

    CarPanel(int x1, int y1, int d, CarQueue queue) {
        delay    = d;
        x        = x1;
        y        = y1;
        car1     = new Car(x, y, this);
        carQueue = queue;
    }

    public void startAnimation() {
        class AnimationRunnable implements Runnable {
            public void run() {
                try {
                    for (int i = 0; i < 100; i++) {
                        direction = carQueue.deleteQueue();

                        switch (direction) {
                            case 0: y -= STEP; break;
                            case 1: y += STEP; break;
                            case 2: x += STEP; break;
                            case 3: x -= STEP; break;
                        }

                        int panelW = getWidth();
                        int panelH = getHeight();

                        if (x < 0) {
                            x = 0;
                            direction = 2;
                        } else if (x + CAR_WIDTH > panelW) {
                            x = panelW - CAR_WIDTH;
                            direction = 3;
                        }

                        if (y < 0) {
                            y = 0;
                            direction = 1;
                        } else if (y + CAR_HEIGHT > panelH) {
                            y = panelH - CAR_HEIGHT;
                            direction = 0;
                        }

                        repaint();
                        Thread.sleep(delay * 1000);
                    }
                } catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        Runnable r = new AnimationRunnable();
        Thread t = new Thread(r);
        t.start();
    }

    public void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        car1.draw(g2, x, y);
    }
}

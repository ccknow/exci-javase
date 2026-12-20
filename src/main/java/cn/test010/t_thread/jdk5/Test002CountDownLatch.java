package cn.test010.t_thread.jdk5;
import java.util.concurrent.CountDownLatch;
import org.junit.Test;

public class Test002CountDownLatch {
    @Test
    public void demoCountDown() {
        int count = 10;
        final CountDownLatch c = new CountDownLatch(count);
        for (int i = 0; i < count; ++i) {
            final int index = i;
            new Thread(new Runnable() {
                @Override
                public void run() {
                    try {
                        Thread.currentThread().sleep(10000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    System.out.println("thread " + index + " has finished...");
                    c.countDown();
                }
            }).start();
        }

        try {
            c.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("now all threads have finished");
    }
}

package cn.test010.t_thread.test004concurrent;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

public class T005Atomic {
    public static void main(String[] args) throws InterruptedException {
        for (int i = 1; i <= 300; i++) {
            t1();
        }
    }

    public static void t1() throws InterruptedException {
        class Worker implements Runnable {
            private AtomicInteger count;
            private CountDownLatch latch;

            public Worker(AtomicInteger count, CountDownLatch latch) {
                this.count = count;
                this.latch = latch;
            }

            public void run() {
                for (int i = 0; i < 100; i++) {
                    count.incrementAndGet();
                }
                latch.countDown();
            }
        }

        AtomicInteger count = new AtomicInteger(0);
        CountDownLatch latch = new CountDownLatch(10);// 两个工人的协作
        Worker w = new Worker(count, latch);
        for (int i = 0; i < 10; i++) {
            new Thread(w).start();
        }
        latch.await();
        // Thread.sleep(1000);
        System.out.println(count.get());
    }

    public static void t2() throws InterruptedException {
        class Worker implements Runnable {
            private Integer i;
            private CountDownLatch latch;

            public Worker(Integer i, CountDownLatch latch) {
                this.i = i;
                this.latch = latch;
            }

            public void run() {
                for (int t = 0; t < 100; t++) {
                    i++;
                }
                latch.countDown();
            }

            public Integer getI() {
                return i;
            }
        }

        int o = 0;
        CountDownLatch latch = new CountDownLatch(10);// 两个工人的协作
        Worker w = new Worker(o, latch);
        for (int i = 0; i < 10; i++) {
            new Thread(w).start();
        }
        latch.await();
        // Thread.sleep(1000);
        System.out.println(w.getI());
    }

}

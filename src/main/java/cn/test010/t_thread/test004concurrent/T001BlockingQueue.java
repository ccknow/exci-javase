package cn.test010.t_thread.test004concurrent;

import java.util.Random;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Delayed;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

public class T001BlockingQueue {
    public static void t1() {
        final Random random = new Random();
        // LinkedBlockingQueue
        // 内部以一个链式结构(链接节点)对其元素进行存储。如果需要的话，这一链式结构可以选择一个上限。如果没有定义上限，将使用 Integer.MAX_VALUE
        // 作为上限。
        // LinkedBlockingQueue 内部以
        // FIFO(先进先出)的顺序对元素进行存储。队列中的头元素在所有元素之中是放入时间最久的那个，而尾元素则是最短的那个。
        final BlockingQueue<Integer> queue = new LinkedBlockingQueue<Integer>(3);
        class Producer implements Runnable {
            public void run() {
                while (true) {
                    try {
                        int i = random.nextInt(100);
                        System.out.println("新增一个");
                        // Thread.sleep(1000);
                        queue.put(i);// 当队列达到容量时候，会自动阻塞的
                        if (queue.size() == 3) {
                            System.out.println("full");
                        }
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        class Consumer implements Runnable {
            public void run() {
                while (true) {
                    try {
                        queue.take();// 当队列为空时，也会自动阻塞
                        Thread.sleep(1000);
                        System.out.println("取走一个");
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        new Thread(new Producer()).start();
        new Thread(new Consumer()).start();
    }

    public static void t2() {
        class Stadium implements Delayed {
            public long trigger;

            public int compareTo(Delayed o) {
                // TODO Auto-generated method stub
                return 0;
            }

            public long getDelay(TimeUnit unit) {
                // TODO Auto-generated method stub
                return 0;
            }
        }

    }

    public static void main(String[] args) {
        t1();

    }
}

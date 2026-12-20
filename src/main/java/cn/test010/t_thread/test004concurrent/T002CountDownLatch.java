package cn.test010.t_thread.test004concurrent;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.CountDownLatch;

public class T002CountDownLatch {
    final static SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public static void main(String[] args) throws Exception {
        t1();
    }

    // 利用它可以实现类似计数器的功能。比如有一个任务A，它要等待其他4个任务执行完毕之后才能执行，此时就可以利用CountDownLatch来实现这种功能了。
    public static void t1() {
        class Worker extends Thread {
            private String workerName;
            private Integer workTime;
            private CountDownLatch latch;

            public Worker(String workerName, int workTime, CountDownLatch latch) {
                this.workerName = workerName;
                this.workTime = workTime;
                this.latch = latch;
            }

            public void run() {
                doWork();// 工作了
                System.out.println("Worker " + workerName + " do work complete at " + sdf.format(new Date()));
                latch.countDown();// 工人完成工作，计数器减一
            }

            private void doWork() {
                try {
                    Thread.sleep(1);
                    // Thread.sleep(workTime);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }

        CountDownLatch latch = new CountDownLatch(2);// 两个工人的协作
        Worker w1 = new Worker("张三", 5000, latch);
        Worker w2 = new Worker("李四", 8000, latch);
        Worker w3 = new Worker("王五", 2000, latch);
        w1.start();//
        w2.start();//

        try {
            latch.await();// 等待w1，w2完成工作
            System.out.println("all work done at " + sdf.format(new Date()));
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            w3.start();// 其他线程完成后，w3线程才能执行。
            latch.countDown();
        }
    }

}

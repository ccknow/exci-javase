package cn.test010.t_thread.test004concurrent;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class T006Executors {
    public static void main(String[] args) throws Exception {
        t3();
    }

    public static void t1() {
        class MyThread extends Thread {
            public void run() {
                System.out.println(Thread.currentThread().getName() + "正在执行。。。");
            }
        }

        // 创建一个可重用固定线程数的线程池
        ExecutorService pool = Executors.newFixedThreadPool(2);
        // ExecutorService pool = Executors.newFixedThreadPool(5);
        // 创建线程
        Thread t1 = new MyThread();
        Thread t2 = new MyThread();
        Thread t3 = new MyThread();
        Thread t4 = new MyThread();
        Thread t5 = new MyThread();
        // 将线程放入池中进行执行
        pool.execute(t1);
        pool.execute(t2);
        pool.execute(t3);
        pool.execute(t4);
        System.out.println("===============");
        pool.execute(t5);
        // 关闭线程池
        pool.shutdown();
    }

    public static void t2() {
        class MyThread extends Thread {
            public void run() {
                System.out.println(Thread.currentThread().getName() + "正在执行。。。");
            }
        }

        // 创建一个单任务线程池
        ExecutorService pool = Executors.newSingleThreadExecutor();
        // 创建线程
        Thread t1 = new MyThread();
        Thread t2 = new MyThread();
        Thread t3 = new MyThread();
        Thread t4 = new MyThread();
        Thread t5 = new MyThread();
        // 将线程放入池中进行执行
        pool.execute(t1);
        pool.execute(t2);
        pool.execute(t3);
        pool.execute(t4);
        System.out.println("===============");
        pool.execute(t5);
        // 关闭线程池
        pool.shutdown();
    }

    public static void t3() throws Exception {
        // 如果线程超过60秒内没执行，那么将被终止并从池中删
        class MyThread extends Thread {
            public MyThread(String name) {
                super(name);
            }

            public void run() {
                try {
                    Thread.sleep(61001);
                } catch (InterruptedException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
                System.out.println(Thread.currentThread().getName() + "正在执行。。。");
            }
        }

        // 创建可变尺寸的线程池
        ExecutorService pool = Executors.newCachedThreadPool();
        // 创建线程
        Thread t1 = new MyThread("t1");
        Thread t2 = new MyThread("t2");
        Thread t3 = new MyThread("t3");
        Thread t4 = new MyThread("t4");
        Thread t5 = new MyThread("t5");
        // 将线程放入池中进行执行
        pool.execute(t1);
        pool.execute(t2);
        // Thread.sleep(5000);
        pool.execute(t3);
        pool.execute(t4);
        System.out.println("===============");
        pool.execute(t5);
        // 关闭线程池
        pool.shutdown();
    }

    public static void t4() throws InterruptedException {
        class MyThread extends Thread {
            public MyThread(String name) {
                super(name);
            }

            public void run() {
                System.out.println(Thread.currentThread().getName() + "正在执行。。。");
            }
        }

        // 创建一个线程池，它可安排在给定延迟后运行命令或者定期地执行。
        ScheduledExecutorService pool = Executors.newScheduledThreadPool(2);
        // 创建实现了Runnable接口对象，Thread对象当然也实现了Runnable接口
        Thread t1 = new MyThread("t1");
        Thread t2 = new MyThread("t2");
        Thread t3 = new MyThread("t3");
        // 将线程放入池中进行执行
        pool.execute(t1);
        Thread.sleep(5000);
        // 使用延迟执行风格的方法
        pool.schedule(t2, 1000, TimeUnit.MILLISECONDS);
        pool.schedule(t3, 2000, TimeUnit.MILLISECONDS);
        // 关闭线程池
        pool.shutdown();
    }

}

package com.t001_thread.ticket;
import java.util.concurrent.locks.ReentrantLock;
class MyRunnable2 implements Runnable {
    private final ReentrantLock lock = new ReentrantLock();
    private Integer num = 500;
    
    @Override
    public void run() {
        for (int i = 0; i < 2000; i++) {
            sale();
        }
    }

    public void sale() {
        lock.lock();
        try {
            if (num > 0) {
                System.out.println(Thread.currentThread().getName() + "卖出第" + num-- + "张");
            }
        } finally {
            lock.unlock();
        }
    }
}

public class Ticket5 {
    public static void main(String[] args) {
        Runnable target = new MyRunnable2();
        new Thread(target, "A").start();
        new Thread(target, "B").start();
        new Thread(target, "C").start();
    }
}

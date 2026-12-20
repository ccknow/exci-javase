package com.t001_thread.ticket;
class MyRunnable1 implements Runnable {
    private Integer num = 50;
    
    @Override
    public void run() {
        for (int i = 0; i < 200; i++) {
            sale();
        }
    }

    synchronized public void sale() {
        if (num > 0) {
            System.out.println(Thread.currentThread().getName() + "卖出第" + num-- + "张");
        }
    }
}

public class Ticket4 {
    public static void main(String[] args) {
        Runnable target = new MyRunnable1();
        new Thread(target, "A").start();
        new Thread(target, "B").start();
        new Thread(target, "C").start();
    }
}

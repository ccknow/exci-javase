package com.t001_thread;

public class T001ThreadLocal {
    public static void main(String[] args) {
        t1();
    }

    public static void t1() {
        final Number number = new Number();
        Thread increaseThread = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    number.increase();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        Thread decreaseThread = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    number.decrease();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        increaseThread.start();
        decreaseThread.start();
    }
}

class Number {
    private int value = 0;
    public synchronized void increase() throws InterruptedException {
        System.out.println("加法");
        value = 10;
        Thread.sleep(1);
        System.out.println("+++++++: " + value);
    }

    public synchronized void decrease() throws InterruptedException {
        System.out.println("减法");
        value = -10;
        Thread.sleep(1);
        System.out.println("-------: " + value);
    }
}

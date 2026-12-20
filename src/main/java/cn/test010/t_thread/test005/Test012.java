package cn.test010.t_thread.test005;

public class Test012 {
    public static void main(String[] argStrings) {
        t1();
    }

    public static void t1() {
        new Thread(new Demox()).start();
        new Thread(new Demoy()).start();
        new Thread(new Demoz()).run();
    }
}

class Demox implements Runnable {
    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println(Thread.currentThread().getName() + "......." + i);
        }
    }
}

class Demoy implements Runnable {
    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println(Thread.currentThread().getName() + "......." + i);
        }
    }
}

class Demoz implements Runnable {
    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println(Thread.currentThread().getName() + "......." + i);
        }
    }
}
package cn.test010.t_thread.test005;

public class Test020 {
    public static void main(String[] argStrings) {
        t1();
    }
    
    public static void t1() {
        Demo020 demo = new Demo020();
        Thread t1 = new Thread(demo);
        Thread t2 = new Thread(demo);
        Thread t3 = new Thread(demo);
        Thread t4 = new Thread(demo);

        t1.start();
        t2.start();
        t3.start();
        t4.start();

        for (int i = 0; i < 100; i++) {
            new Thread(demo).start();
        }
    }
}

class Demo020 implements Runnable {
    private int tick = 1000;
    Object object = new Object();

    public void run() {
        synchronized (object) {
            while (tick > 0) {
                System.out.println(Thread.currentThread().getName() + "....." + tick--);
            }
        }
    }
}

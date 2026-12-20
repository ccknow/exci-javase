package cn.test010.t_thread.test005;

public class Test002 {
    public static void main(String[] argStrings) {
        t1();
    }

    public static void t1() {
        Client c1 = new Client();
        // Client c2 = new Client();
        Thread t1 = new Thread(c1);
        Thread t2 = new Thread(c1);
        t1.start();
        t2.start();// 解决了两个问题：1、Java只能单继承的问题；2、同一个Thread实例只能开启同一个start线程的问题

//      Client2 cc = new Client2();
//      Thread t1 = new Thread(cc);
//      //Thread t2 = new Thread(cc,"vv");
//      t1.start();
//      t1.start();
    }
}

class Client implements Runnable {
    private int tick = 100;

    @Override
    public void run() {
        while (tick > 1) {
            System.out.println(Thread.currentThread().getName() + "@@@" + tick--);
        }
    }
}

class Client2 extends Thread {
    private int tick = 100;

    @Override
    public void run() {
        while (tick > 0) {
            System.out.println(Thread.currentThread().getName() + "@@@" + tick--);
        }
    }
}
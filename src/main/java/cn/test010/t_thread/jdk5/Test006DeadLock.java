package cn.test010.t_thread.jdk5;

//死锁  同步中嵌套同步
public class Test006DeadLock {
    public static void main(String ars[]) {
        t1();
    }
    
    public static void t1() {
        Test006Ticket t = new Test006Ticket();
        Thread t1 = new Thread(t);
        Thread t2 = new Thread(t);
        t1.start();
        t2.start();
    }
}

class Test006Ticket implements Runnable {
    Object obj = new Object();
    int i = 0;
    boolean flag = true;

    public void run() {
        if (flag) {
            flag = false;
            synchronized (obj) {
                show();
            }
        } else {
            while (true) {
                show();
            }
        }
    }

    synchronized void show() {
        synchronized (obj) {
            for (; i < 100; i++) {
                System.out.println("t= " + i);
            }
        }
    }
}

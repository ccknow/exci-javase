package cn.test010.t_thread.jdk5;

/*
同步的另一个弊端：
容易引发死锁。
开发时，尽量避免同步嵌套的情况。
*/
public class Test007DeadLock {
    public static void main(String[] args) throws Exception {
        t1();
    }

    public static void t1() throws Exception {
        Test007Ticket t = new Test007Ticket();
        Thread t1 = new Thread(t);
        Thread t2 = new Thread(t);
        t1.start();
        Thread.sleep(10);
        t.flag = false;
        t2.start();
    }
}

class Test007Ticket implements Runnable {
    private int num = 1000;
    boolean flag = true;
    Object obj = new Object();

    public void run() {
        if (flag) {
            while (true) {
                synchronized (obj) {
                    sale();
                }
            }
        } else {
            while (true) {
                this.sale();
            }
        }
    }

    // 同步函数。
    public synchronized void sale() {
        synchronized (obj) {
            if (num > 0) {
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                }
                System.out.println(Thread.currentThread().getName() + "..sale:" + num--);
            }
        }
    }
}

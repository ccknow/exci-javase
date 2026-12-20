package cn.test010.t_thread.jdk5;

//死锁演示，：此程序写十遍
public class Test005DeadLock {
    public static void main(String[] args) {
        t1();
    }
    
    public static void t1() {
        Thread t1 = new Thread(new Test005Dead(true));
        Thread t2 = new Thread(new Test005Dead(false));
        t1.start();
        t2.start();
    }
}

class Test005Dead implements Runnable {
    private boolean flag;

    Test005Dead(boolean flag) {
        this.flag = flag;
    }

    public void run() {
        if (flag) {
            synchronized (Test005My.aa) {
                System.out.println("if aa");
                synchronized (Test005My.bb) {
                    System.out.println("if bb");
                }
            }

        } else {
            synchronized (Test005My.bb) {
                System.out.println("else bb");
                synchronized (Test005My.aa) {
                    System.out.println("else aa");
                }
            }

        }
    }
}

class Test005My {
    static Object aa = new Object();
    static Object bb = new Object();
}
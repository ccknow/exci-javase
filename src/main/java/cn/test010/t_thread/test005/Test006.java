package cn.test010.t_thread.test005;

//演示死锁：两种锁，相互等待对方释放资源
public class Test006 {
    public static void main(String[] arg) {
        t1();
    }

    public static void t1() {
        new Thread(new DDDD(true)).start();
        new Thread(new DDDD(false)).start();
    }
}

class DDDD implements Runnable {
    private boolean flag;

    public DDDD(boolean flag) {
        this.flag = flag;
    }

    private int money = 1000;

    @Override
    public void run() {
        if (flag) {
            synchronized (TTT.t1) {
                synchronized (TTT.t2) {
                    while (money > 0) {
                        System.out.println(Thread.currentThread().getName() + "....." + money--);
                    }
                }
            }
        } else {
            synchronized (TTT.t2) {
                synchronized (TTT.t1) {
                    while (money > 0) {
                        System.out.println(Thread.currentThread().getName() + "....." + money--);
                    }
                }
            }
        }
    }
}

class TTT {
    public static TTT t1 = new TTT();
    public static TTT t2 = new TTT();
}

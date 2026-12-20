package cn.test010.t_thread.test005;

//同步的两个前提：1、有至少两个线程；2、同步锁用的是同一个
public class Test018 {
    public static void main(String[] args) throws Exception {
        t1();
    }

    public static void t1() throws Exception {
        Sale sale = new Sale();
        new Thread(sale).start();

        Thread.sleep(10);
        sale.setFlag(false);
        new Thread(sale).start();
    }
}

class Sale implements Runnable {
    private int tick = 1000;
    Object object = new Object();
    private boolean flag = true;

    @Override
    public void run() {
        if (flag) {
            while (tick > 0) {
                synchronized (this) {
                    System.out.println(Thread.currentThread().getName() + "....." + tick--);
                }
            }
        } else {
            while (tick > 0) {
                show();
            }
        }
    }

    private synchronized void show() {
        System.out.println(Thread.currentThread().getName() + "....." + tick--);
    }

    public void setFlag(boolean flag) {
        this.flag = flag;
    }
}
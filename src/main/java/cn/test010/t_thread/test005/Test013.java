package cn.test010.t_thread.test005;

public class Test013 {
    public static void main(String[] argStrings) throws InterruptedException {
        t1();
    }

    public static void t1(){
        MyThread my = new MyThread();
        new Thread(my).start();
        new Thread(my).start();
    }
}

class MyThread implements Runnable {
    private int i;

    @Override
    public void run() {
        while (true) {
            System.out.println(Thread.currentThread().getName() + "...." + i++);
            try {
                Thread.sleep((long) (Math.random() * 100));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (i == 50) {
                break;
            }
        }
    }
}
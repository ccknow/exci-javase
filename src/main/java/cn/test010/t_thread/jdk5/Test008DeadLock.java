package cn.test010.t_thread.jdk5;

/*程序中只有某一个线程执行所有的任务，解决办法：
 * 把可能出现错误的代码抽取出来，单独封装成一个方法，run()方法调用执行即可
 * 
 * 思考：同步函数用的是哪一个锁？
 * this
 * 非静态函数必须被对象调用，那么函数都有一个所属对象引用。就是this
 * show();  默认的是this.show();
 * 所以同步函数使用的锁是this
 * 验证：使用两个线程卖票，一个线程在同步代码块中，一个线程在同步函数中。都在执行卖票动作
 * 如果是同步了，就不会出现错误的数值（0 -1  -2）
 * 如果没有同步，就会出现错误数值（0  -1  -2）
 * 
 *验证程序：同步函数使用的锁是this
 *
 */
public class Test008DeadLock {
    public static void main(String args[]) {
        Test008Ticket t = new Test008Ticket();
        Thread t0 = new Thread(t);
        Thread t1 = new Thread(t);
        // Thread t2=new Thread(t);
        // Thread t3=new Thread(t);
        t0.start();
        try {
            Thread.sleep(10);
        } catch (Exception e) {
        }
        t.flag = false;
        t1.start();
        // t2.start();
        // t3.start();

    }
}

class Test008Ticket implements Runnable {
    private int tick = 100;
    Object obj = new Object();
    boolean flag = true;

    public void run() {
        if (flag) {
            while (true) {
                /*
                 * if (tick>0) { try{Thread.sleep(100);}catch(Exception e){}
                 * System.out.println(Thread.currentThread().getName()+"...."+tick--); }
                 */
                // show(); //默认的是this.show();
                synchronized (this) {
                    if (tick > 0) {
                        try {
                            Thread.sleep(100);
                        } catch (Exception e) {
                        }
                        System.out.println(Thread.currentThread().getName() + "..AAA.." + tick--);
                    }
                }
            }
        } else {
            while (true) {
                 show();
            }
        }         
    }

    /*
     * 如过同步函数被静态修饰后，使用的锁是神马呢？
     * 通过验证，发现不再是this，因为静态方法中也不可以是this 
     * 静态进内存时，内存中没有本类对象，但是一定有该类对应的字节码文件
     * 类名.class  该对象的类型是Class
     * 
     * 静态同步方法使用的锁是该方法所在类的字节码文件----类名.class
     */
    public synchronized void show() {
        if (tick > 0) {
            try {
                Thread.sleep(100);
            } catch (Exception e) {
            }
            System.out.println(Thread.currentThread().getName() + "..GGG.." + tick--);
        }
    }
}
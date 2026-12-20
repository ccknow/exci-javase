package cn.test010.t_thread.test005;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Test011 {
    public static void main(String[] argStrings) {
        t1();
    }

    public static void t1() {
        // Resource resource = new Resource();
        
    }
}

class Get implements Runnable {

    @Override
    public void run() {
        // TODO Auto-generated method stub

    }

}

class Resource {
    private String name;
    private int count = 1;
    private boolean flag = false;
    private Lock lock = new ReentrantLock();
    private Condition condition = lock.newCondition();

    public void set(String name) {
        lock.lock();
        try {
            while (flag) {
                condition.await();
            }
            this.name = name + "--" + count++;
            System.out.println(Thread.currentThread().getName() + "...生产者..." + this.name);
            flag = true;
            condition.signal();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            lock.unlock();
        }
    }

    public void out() {
        try {
            while (!flag) {
                condition.await();
            }
            System.out.println(Thread.currentThread().getName() + "...消费者..." + this.name);
            flag = false;
            this.notifyAll();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            lock.unlock();
        }
    }
}
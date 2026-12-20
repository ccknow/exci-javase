package cn.test010.t_thread.jdk5;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public class Test002CountDownLatch002 {
    public static void main(String[] args) {
        t1();
    }
    
    public static void t1(){
        Integer count = 10;
        final CountDownLatch c = new CountDownLatch(count);
        for (int i = 0; i < count; ++i) {
            final int index = i;
            new Thread(new CountDownLatchTest(c,index)).start();
        }

        try {
            c.await(50000,TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            System.err.println("-------");
            e.printStackTrace();
        }
        Thread.currentThread().interrupt();
        System.out.println("now all threads have finished");
    }
}

class CountDownLatchTest implements Runnable{
    private CountDownLatch countDownLatch;
    private Integer index;
    public CountDownLatchTest(CountDownLatch c,Integer i){
        this.countDownLatch = c;
        this.index = i;
    }
    public CountDownLatch getCountDownLatch() {
        return countDownLatch;
    }
    public void setCountDownLatch(CountDownLatch countDownLatch) {
        this.countDownLatch = countDownLatch;
    }
    @Override
    public void run() {
        try {
            Thread.currentThread().sleep(10000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("thread " + index + " has finished...");
        this.countDownLatch.countDown();
    }
}

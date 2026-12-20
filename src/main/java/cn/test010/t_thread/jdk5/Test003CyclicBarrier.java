package cn.test010.t_thread.jdk5;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

import org.junit.Test;

public class Test003CyclicBarrier {
    public static void main(String[] args) {
        demoCountDown();
    }
    @Test
    public static void demoCountDown() {
        int count = 10;
        final CyclicBarrier c = new CyclicBarrier(count);
        for (int i = 0; i < count; ++i) {
            final int index = i;
            new Thread(new Runnable() {
                @Override
                public void run() {
                    try {
                        Thread.currentThread().sleep(10000);
                        System.out.println("thread " + index + " has finished...");
                        c.await();
                        //System.out.println("执行完毕");
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    } catch (BrokenBarrierException e) {
                        e.printStackTrace();
                    }
                }
            }).start();
        }

        while(c.getNumberWaiting() != 8){
            System.out.println(c.getNumberWaiting());
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
//        try {
//            c.await();
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        } catch (BrokenBarrierException e) {
//            e.printStackTrace();
//        }
        System.out.println("now all threads have finished");
    }
}

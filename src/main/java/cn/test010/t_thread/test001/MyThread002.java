package cn.test010.t_thread.test001;

import java.util.Timer;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

public class MyThread002 implements Callable<Integer> {

    @Override
    public Integer call() throws Exception {
        Integer result = 1;
        for(int i = 1; i<20; i++){
            result = i+ 1 ;
        }
        return result;
    }
    
    public static void main(String[] args) {
        t1();
    }
    
    public static void t1(){
        MyThread002 my = new MyThread002();
        FutureTask<Integer> fu = new FutureTask<>(my);
        Integer result = null;
        new Thread(fu).start();
        try {
            result = fu.get();
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
        System.out.println(result);
    }

    public static void t2(){
        new Thread(){
            public void run(){
                System.out.println("---------------");
            }
        }.start();

        new Thread(new Runnable(){
            @Override
            public void run() {
                System.out.println("我爱小官");
            }
        }){
            @Override
            public void run() {
                System.out.println("小官爱我");
            }
        }.start();
    }
    
    public static void t3(){
        Timer timer = new Timer();
        MyTimerTask tt = new MyTimerTask();
        timer.schedule(tt, 0, 2000);
    }
    
    public static void t4(){
        TTT t = new TTT();
        ExecutorService tp = Executors.newFixedThreadPool(1000);
        
        
        System.out.println(tp.getClass());
        for(int i=1; i<=1000; i++){
            //tp.execute(t);
        }
        tp.shutdown();
    }
    
    
    
}

class TTT implements Callable{

    @Override
    public Object call() throws Exception {
        // TODO Auto-generated method stub
        return null;
    }
    
}

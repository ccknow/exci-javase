 package cn.test010.t_thread.jdk5;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;

public class Test001 {
    public static void main(String[] sg){
        t4();
    }
    
    private static void t(){
        Executors exe = null;//创建线程池的工具类
        Executor ex = null;//线程池的顶级接口。
        ExecutorService es = null;//真正的线程池接口。继承自Executor接口
        ScheduledExecutorService ses = null;//具有任务调度功能的线程池接口,继承自ExecutorService接口，和Timer/TimerTask类似，解决那些需要任务重复执行的问题。
        ThreadPoolExecutor tpe = null;//ExecutorService接口的默认实现。
        ScheduledThreadPoolExecutor stpe = null;//具有任务调度功能的线程池实现,继承自ThreadPoolExecutor类，实现了ScheduledExecutorService接口
    }

    private static void t1(){
        //要配置一个线程池是比较复杂的，尤其是对于线程池的原理不是很清楚的情况下，很有可能配置的线程池不是较优的，因此在Executors类里面提供了一些静态工厂，生成一些常用的线程池。
        /*创建一个单线程的线程池。这个线程池只有一个线程在工作，也就是相当于单线程串行执行所有任务。
         *如果这个唯一的线程因为异常结束，那么会有一个新的线程来替代它。此线程池保证所有任务的执行顺序按照任务的提交顺序执行。
         */
        ExecutorService pool = Executors.newSingleThreadExecutor();
        Thread t1 = new MyThread001();
        Thread t2 = new MyThread001();
        Thread t3 = new MyThread001();
        Thread t4 = new MyThread001();
        Thread t5 = new MyThread001();

        //将线程放入池中进行执行
        pool.execute(t1);
        pool.execute(t2);
        pool.execute(t3);
        pool.execute(t4);
        pool.execute(t5);

        //关闭线程池
        pool.shutdown();
    }

    private static void t2(){
        /*创建固定大小的线程池。每次提交一个任务就创建一个线程，直到线程达到线程池的最大大小。
         *线程池的大小一旦达到最大值就会保持不变，如果某个线程因为执行异常而结束，那么线程池会补充一个新线程。
         */
        ExecutorService pool = Executors.newFixedThreadPool(10);
        Thread t1 = new MyThread001();
        Thread t2 = new MyThread001();
        Thread t3 = new MyThread001();
        Thread t4 = new MyThread001();
        Thread t5 = new MyThread001();

        //将线程放入池中进行执行
        pool.execute(t1);
        pool.execute(t2);
        pool.execute(t3);
        pool.execute(t4);
        pool.execute(t5);

        //关闭线程池
        pool.shutdown();
    }

    private static void t3(){
        /*创建一个可缓存的线程池。如果线程池的大小超过了处理任务所需要的线程，那么就会回收部分空闲（60秒不执行任务）的线程，
         *当任务数增加时，此线程池又可以智能的添加新线程来处理任务。
         *此线程池不会对线程池大小做限制，线程池大小完全依赖于操作系统（或者说JVM）能够创建的最大线程大小。
         */
        ExecutorService pool = Executors.newCachedThreadPool();
        Thread t1 = new MyThread001();
        Thread t2 = new MyThread001();
        Thread t3 = new MyThread001();
        Thread t4 = new MyThread001();
        Thread t5 = new MyThread001();

        //将线程放入池中进行执行
        pool.execute(t1);
        pool.execute(t2);
        pool.execute(t3);
        pool.execute(t4);
        pool.execute(t5);

        //关闭线程池
        pool.shutdown();
    }

    private static void t4(){
        //创建一个大小无限的线程池。此线程池支持定时以及周期性执行任务的需求。
        ExecutorService pool = Executors.newScheduledThreadPool(10);
        Executors.newWorkStealingPool();
        Thread t1 = new MyThread001();
        Thread t2 = new MyThread001();
        Thread t3 = new MyThread001();
        Thread t4 = new MyThread001();
        Thread t5 = new MyThread001();

        //将线程放入池中进行执行
        pool.execute(t1);
        pool.execute(t2);
        pool.execute(t3);
        pool.execute(t4);
        pool.execute(t5);

        //关闭线程池
        pool.shutdown();
    }
    
}

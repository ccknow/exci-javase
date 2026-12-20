package cn.test010.t_thread.jdk5;
public class MyThread001 extends Thread{
    public void run() {
        System.out.println(Thread.currentThread().getName() + "正在执行。。。");
        
        //new 一个临时对象，然后再构造方法中传参数
        
        
        
        this.interrupt();
    }
}

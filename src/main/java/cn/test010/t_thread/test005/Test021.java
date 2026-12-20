package cn.test010.t_thread.test005;

public class Test021 extends Thread {
    private static int tick = 100;//如果不是static，则给每个线程都分配了100张票
    public void run(){
        while(tick>0){
            System.out.println(Thread.currentThread().getName()+"....."+tick--);
        }
    }
    
    public static void main(String[] argStrings){
        t1();
    }
    
    public static void t1() {
        Test021 t1 = new Test021();
        Test021 t2 = new Test021();
        Test021 t3 = new Test021();
        Test021 t4 = new Test021();
        
        t1.start();
        t2.start();
        t3.start();
        t4.start(); 
        
//      t1.start();
//      t1.start();
//      t1.start();
//      t1.start();  //会出一个异常：线程状态异常，此异常的原因是已经开启的线程不需要再次开启。
    }
}

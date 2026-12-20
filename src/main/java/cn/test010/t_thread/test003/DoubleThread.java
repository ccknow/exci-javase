package cn.test010.t_thread.test003;

import java.util.concurrent.Executors;

/**
 * 
来自于阿里：
「请寻求最优解，不要简单的synchronized」
 请用两个线程交替输出A1B2C3D4...，A线程输出字母，B线程输出数字，要求A线程首先执行，B线程其次执行！（多种同步机制的运用）
 *
 */
public class DoubleThread {
    public static void main(String[] args) throws InterruptedException {
        t1();
    }
    
    public static void t1(){
        ThreadM m = new ThreadM();
        ThreadN n = new ThreadN();
        m.setN(n);
        m.start();
        n.start();  
    }
    
    public static void t2(){
        Executors.newCachedThreadPool(); 
    }
}

//
class ThreadM extends Thread{
    String lock = "LOCK";
    private ThreadN n;
    
    public ThreadM() {
        super();
    }

    public void setN(ThreadN n) {
        this.n = n;
    }

    public void run() {
        for(char i = 'A'; i <= 'Z'; i++){
            synchronized (lock) {
                System.out.print(i);
                
                //如果m先获取到了执行权，必须要将n线程状态设置为true，否则两个线程会同时等待
                this.n.setRunFlag(true);//此行作用是当
                
                lock.notify();
                try {
                    //因为题目要求最后一次打印数字，所以此处不需要判断执行wait操作
                    //会有n线程为其执行notify操作，不会让其死锁
                    if(i!= 'Z') {
                        //lock.wait();
                    }
                    lock.wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}

class ThreadN extends Thread{
    String lock = "LOCK";
    private boolean runFlag = false;
    
    public ThreadN() {
        super();
    }
    
    public void setRunFlag(boolean runFlag) {
        this.runFlag = runFlag;
    }

    public void run() {
        for(int i = 'A', j=1; i <= 'Z'; i++, j++){
            synchronized (lock) {
                //此行作用是：如果n线程先获取执行权，暂停执行，让m线程先打印
                //仅在第一次n先获取了执行权的时候需要判断，以后的遍历不会，所以runFlag第一次判断后永久修改成了true
                if(!runFlag) {
                    runFlag = true;
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                
                lock.notify();
                System.out.print(j);
                try {
                    //因为最后一次打印数字，所以需要判断
                    //如果是是最后一次打印，则不需要wait，否则，没有其他线程为其执行notify唤醒工作
                    if(i!= 'Z') {
                        lock.wait();
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}

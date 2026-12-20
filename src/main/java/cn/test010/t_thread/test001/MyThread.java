package cn.test010.t_thread.test001;
public class MyThread extends Thread{
    public void run(){
        t2();
    }
    
    public void t2(){
        //一般来说，被线程执行的代码肯定是比较耗时的。所以我们用循环改进
        while(true){
            try {
                System.err.println("-----------");
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    
    public void t1(){
        //一般来说，被线程执行的代码肯定是比较耗时的。所以我们用循环改进
        for (int x = 1; x <= 5; x++) {
            System.out.println(this.getName()+"   "+this.getId()+"   "+x);
        }
    }
}

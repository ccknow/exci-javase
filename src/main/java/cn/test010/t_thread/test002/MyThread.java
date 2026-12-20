package cn.test010.t_thread.test002;

public class MyThread extends Thread{
    public MyThread(){}
    public MyThread(String name){
        super(name);
    }
    @Override
    public void run(){
        for(int x = 0; x <=5; x++){
            System.out.println(this.getName() + ":" + x);
        }
    }
}

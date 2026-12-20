package cn.test010.t_thread.test001;

public class AddCount implements Runnable{
    private int i ;
    public int getI() {
        return this.i;
    }
    public void setI() {
        this.i = (i ++) ;
        System.out.println(this.i);
    }
    
    public void run(){
        for(int b =0; b<3000; b++){
            i ++;
        }
    }
    public static void main(String[] args) throws Exception {
        AddCount a = new AddCount();
        Thread t1 = new Thread(a);
        Thread t2 = new Thread(a);
        //Thread t3 = new Thread(a);
        //Thread t4 = new Thread(a);
        t1.start();
        t2.start();
        
        
        
        Thread.sleep(9000L);
        System.out.println(a.getI());

    }
}

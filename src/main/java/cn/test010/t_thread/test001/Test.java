package cn.test010.t_thread.test001;

public class Test {
    public static void main(String[] args){
        Test t = new Test();
        t.t11();
    }
    
    public void t11(){
        MyThread mt1 = new MyThread();
        mt1.start();
        try {
            System.out.println("++++++++++");
            Thread.sleep(5000L);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        while(true){
            try {
                Thread.sleep(500L);
                System.out.println(mt1.isInterrupted());
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            
            //mt1.interrupt();
        }
        
    }
    
    public void t1(){
        MyThread mt1 = new MyThread();
        MyThread mt2 = new MyThread();
        MyThread mt3 = new MyThread();
        mt1.start();
        mt2.start();
        mt3.start();
        for(int x = 1; x <= 5; x++){
            System.out.println(x+"主线程执行"+Thread.currentThread().getName());
        }
    }

    public void t2(){
        MyThread mt1 = new MyThread();
        MyThread mt2 = new MyThread();
        MyThread mt3 = new MyThread();
        mt1.start();
        mt2.start();
        mt3.start();
        while(true){
            if(!mt1.isAlive() && !mt2.isAlive() && !mt3.isAlive()){
                break;
            }
        }
        for(int x = 1; x <= 5; x++){
            System.out.println(x+"主线程执行"+Thread.currentThread().getName());
        }
    }
}

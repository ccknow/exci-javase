package cn.test010.t_thread.test002;

public class Test {
    public static void main(String[] rags){
        Test t = new Test();
        t.t1();
    }
    
    public void t1(){
        MyThread mt = new MyThread("aaa");
        mt.start();
        
    }
}

package cn.test010.t_thread.test005;
public class Test004 {
	public static void main(String[] argStrings){
		t1();
	}
	
    public static void t1() {
        ThisLock thisLock = new ThisLock();
        new Thread(thisLock).start();
        new Thread(thisLock).start();
        new Thread(thisLock).start();
        new Thread(thisLock).start();
    }
}

class ThisLock implements Runnable{
	private int tick = 1000;
	public void run(){
		while(tick>0){
			show();
		}
	}

	private synchronized void show(){
		if(tick>0){
			System.out.println(Thread.currentThread().getName()+"...."+tick--);
		}
	}
}
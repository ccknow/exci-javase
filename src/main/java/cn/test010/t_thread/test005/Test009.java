package cn.test010.t_thread.test005;

//想实现这样的结果：存一个面包，取一个面包
//Java中给所有等待的线程准备了一个区域，叫做线程池。notify唤醒的是线程池中的线程。
//等待和唤醒必须是同一个锁
//因为锁可以是任意类的对象，所以，wait和notify两个方法被定义在了Object中
//notify唤醒的是线程池中的第一个
//当出现多个生产者消费者的情况的时候，必须要用while判断flag的标志，并且，必须要用notifyAll
//新的问题，如果用notifyAll则唤醒了所有线程，但是我们的本意只想唤醒某一方的线程，改如何去做？
public class Test009 {
    public static void main(String[] argStrings) {
        t1();
    }
    
    public static void t1() {
        Home home = new Home();
        new Thread(new InHome(home)).start();
        new Thread(new OutHome(home)).start();
        new Thread(new InHome(home)).start();
        new Thread(new OutHome(home)).start();
    }
}

//面试场景：来一个人，面一个
class InHome implements Runnable {
    private Home home;

    public InHome(Home home) {
        super();
        this.home = home;
    }

    public Home getHome() {
        return home;
    }

    public void setHome(Home home) {
        this.home = home;
    }

    @Override
    public void run() {
        int x = 0;
        while (true) {
            synchronized (Test009.class) {
                while (home.getFlag()) {// 如果true，则有人面试，等待；为false，无人面试，通知面试
                    try {
                        Test009.class.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                if (x == 0) {
                    home.setName("IT网络部面试");
                    System.out.println("。。。。IT网络部面试");
                }
                if (x == 1) {
                    home.setName("销售部面试");
                    System.out.println("。。。。销售部面试");
                }
                if (x == 2) {
                    home.setName("后勤部面试");
                    System.out.println("。。。。后勤部面试");
                }
                x = (x + 1) % 3;
                home.setFlag(true);
                Test009.class.notifyAll();
            }
        }
    }
}

class OutHome implements Runnable {
    private Home home;

    public OutHome(Home home) {
        super();
        this.home = home;
    }

    public Home getHome() {
        return home;
    }

    public void setHome(Home home) {
        this.home = home;
    }

    @Override
    public void run() {
        while (true) {
            synchronized (Test009.class) {
                while (home.getFlag()) {// 如果true，则有人面试
                    System.out.println(home.getName() + "......完毕");
                    home.setFlag(false);
                    Test009.class.notifyAll();
                }
                try {
                    Test009.class.wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}

class Home {
    private String name;
    private boolean flag;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean getFlag() {
        return flag;
    }

    public void setFlag(boolean flag) {
        this.flag = flag;
    }
}
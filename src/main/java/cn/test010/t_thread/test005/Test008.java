package cn.test010.t_thread.test005;

//想实现这样的结果：存一个面包，取一个面包
//Java中给所有等待的线程准备了一个区域，叫做线程池。notify唤醒的是线程池中的线程。
//等待和唤醒必须是同一个锁
//因为锁可以是任意类的对象，所以，wait和notify两个方法被定义在了Object中
//notify唤醒的是线程池中的第一个
//当出现多个生产者消费者的情况的时候，必须要用while判断flag的标志，并且，必须要用notifyAll
//新的问题，如果用notifyAll则唤醒了所有线程，但是我们的本意只想唤醒某一方的线程，改如何去做？
public class Test008 {
    public static void main(String[] argStrings) {
        t1();
    }

    public static void t1() {
        Break brk = new Break();
        InBreak in = new InBreak(brk);
        OutBreak out = new OutBreak(brk);

        new Thread(in).start();
        new Thread(out).start();
    }
}

class InBreak implements Runnable {
    private Break brk;

    public InBreak(Break brk) {
        super();
        this.brk = brk;
    }

    @Override
    public void run() {
        int x = 0;
        while (true) {
            synchronized (brk) {
                while (brk.getFlag()) {// 如果是false，则表示没有面包，要生产一个面包；如果是true，则表示有面包，等人吃完再生产
                    try {
                        brk.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                if (x == 0) {
                    brk.setName("1全麦面包");
                    brk.setSex("1淡淡的谷香");
                    System.out.println("----生产了1号面包：全麦的");
                }
                if (x == 1) {
                    brk.setName("2酸酵面包");
                    brk.setSex("2酸酸的感觉");
                    System.out.println("----生产了2号面包：酸酸的");
                }
                if (x == 2) {
                    brk.setName("3吐司");
                    brk.setSex("3清香");
                    System.out.println("----生产了3号面包：清香土司");
                }
                x = (x + 1) % 3;
                brk.setFlag(true);// 表示此时已经有面包啦
                brk.notify();
            }
        }
    }

    public Break getBrk() {
        return brk;
    }

    public void setBrk(Break brk) {
        this.brk = brk;
    }
}

class OutBreak implements Runnable {
    private Break brk;

    public OutBreak(Break brk) {
        super();
        this.brk = brk;
    }

    @Override
    public void run() {
        while (true) {
            synchronized (brk) {
                if (brk.getFlag()) {// 如果为true，则吃面包，否则等待生产面包
                    System.out.println("我吃！！" + brk.getName() + "......." + brk.getSex());
                    brk.setFlag(false);// 吃完面包，把标致位设为false，表示没有面包啦。
                    brk.notify();
                } else {
                    try {
                        brk.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    public Break getBrk() {
        return brk;
    }

    public void setBrk(Break brk) {
        this.brk = brk;
    }
}

class Break {
    private String name;
    private String sex;
    private boolean flag = false;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public boolean getFlag() {
        return flag;
    }

    public void setFlag(boolean flag) {
        this.flag = flag;
    }
}
package cn.test010.t_thread.test005;

public class Test005 {
    public static void main(String[] argStrings) {
        t1();
    }

    public static void t1() {
        Custom custom = new Custom();
        new Thread(custom).start();
        new Thread(custom).start();
        new Thread(custom).start();
        new Thread(custom).start();
        new Thread(custom).start();
        new Thread(custom).start();
        new Thread(custom).start();
        new Thread(custom).start();
        new Thread(custom).start();
        new Thread(custom).start();
        new Thread(custom).start();

        new Thread(new Custom()).start();
        new Thread(new Custom()).start();
        new Thread(new Custom()).start();
        new Thread(new Custom()).start();
        new Thread(new Custom()).start();
        new Thread(new Custom()).start();
        new Thread(new Custom()).start();
        new Thread(new Custom()).start();
        new Thread(new Custom()).start();
        new Thread(new Custom()).start();
        new Thread(new Custom()).start();
    }
}

class Single1 {// 不会产生并发问题，所以在实际工作中，用这个。饿汉式
    private static final Single1 s1 = new Single1();

    private Single1() {
    }

    public static Single1 getInstance() {
        return s1;
    }
}

class Single2 {
    private static Single2 s2 = null;

    private Single2() {
    }

    public static synchronized Single2 getInstance() {// 此时解决了多线程的同步问题，但是新问题是：比较低效，参见Single3
        if (s2 == null) {
            s2 = new Single2();
        }
        return s2;
    }
}

class Single3 {
    private static Single3 single3 = null;

    private Single3() {
    }

    public static Single3 getInstance() {
        if (single3 == null) {
            synchronized (Single3.class) {
                if (single3 == null) {
                    single3 = new Single3();
                }
            }
        }
        return single3;
    }
}

//最完美的懒汉式：
final class Single4 {
    private Single4() {
    }

    private final static class SS {
        private static final Single4 INSTANCE = new Single4();
    }

    public static Single4 getInstance() {
        return SS.INSTANCE;
    }
}

class Custom implements Runnable {
    @Override
    public void run() {
        Single4 s = Single4.getInstance();
        System.out.println(s);
    }
}

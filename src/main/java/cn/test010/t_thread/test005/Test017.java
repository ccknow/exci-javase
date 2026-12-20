package cn.test010.t_thread.test005;

public class Test017 extends Thread {
    public void run() {
        for (int i = 0; i < 20; i++) {
            System.out.println("哈哈哈哈");
        }
    }

    public static void main(String[] argStrings) {
        t1();
    }

    public static void t1() {
        Test017 tt = new Test017();
        tt.start();

        for (int i = 0; i < 100; i++) {
            new Demo();
        }

        System.gc();
        for (int i = 0; i < 100; i++) {
            System.out.println("这是主线程");
        }

        Demo2 a1 = new Demo2("红红");
        Demo2 a2 = new Demo2("绿绿");

        a1.start();
        a2.start();
        for (int i = 0; i < 20; i++) {
            System.out.println(".....over...." + i + "....." + Thread.currentThread().getName());
        }
    }
}

class Demo {
    @Override
    public void finalize() {
        System.out.println("执行了垃圾回收");
    }
}

class Demo2 extends Thread {
    private String name_thread;

    public String getName_thread() {
        return name_thread;
    }

    public void setName_thread(String name_thread) {
        this.name_thread = name_thread;
    }

    Demo2() {
        super();
    }

    Demo2(String name) {
        super(name);
        this.name_thread = name;
    }

    public void run() {
        for (int i = 0; i < 20; i++) {
            System.out.println(name_thread + "。。。。i=" + i + ".....thread_name=" + Thread.currentThread().getName());
        }
    }
}

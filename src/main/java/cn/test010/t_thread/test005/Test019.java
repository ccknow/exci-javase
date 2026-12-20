package cn.test010.t_thread.test005;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Test019 {
    public static void main(String... strings) throws Exception {
        t1();
    }
    
    public static void t1() {
        int i = 0;
        List<String> ss = new ArrayList<String>();
        ExecutorService es = Executors.newFixedThreadPool(3);
        NewThread1 nt1 = new NewThread1();
        NewThread2 nt2 = new NewThread2();
        NewThread3 nt3 = new NewThread3();

        Future<String> f1 = es.submit(nt1);
        Future<String> f2 = es.submit(nt2);
        Future<String> f3 = es.submit(nt3);

        while (true) {
            if (f1.isDone() && f2.isDone() && f3.isDone()) {
                ss.addAll(nt1.getStrings());
                ss.addAll(nt2.getStrings());
                ss.addAll(nt3.getStrings());
                break;
            } else {
                i++;
            }
        }
        es.shutdown();
        System.out.println(ss);
        System.out.println("end......" + ss.size() + "...." + i);
    }
}

class NewThread1 implements Callable<String> {
    private List<String> strings;

    public NewThread1() {
        super();
        strings = new ArrayList<String>();
    }

    @Override
    public String call() throws Exception {
        for (int i = 0; i < 5; i++) {
            strings.add("x" + i + "x");
            System.out.println(Thread.currentThread().getName() + ".........x" + i + "x");
        }
        return "xx";
    }

    public List<String> getStrings() {
        return strings;
    }
}

class NewThread2 implements Callable<String> {
    private List<String> strings;

    public NewThread2() {
        super();
        strings = new ArrayList<String>();
    }

    @Override
    public String call() throws Exception {
        for (int i = 0; i < 5; i++) {
            strings.add("y" + i + "y");
            System.out.println(Thread.currentThread().getName() + ".........y" + i + "y");
        }
        return "yy";
    }

    public List<String> getStrings() {
        return strings;
    }
}

class NewThread3 implements Callable<String> {
    private List<String> strings;

    public NewThread3() {
        super();
        strings = new ArrayList<String>();
    }

    @Override
    public String call() throws Exception {
        for (int i = 0; i < 5; i++) {
            strings.add("z" + i + "z");
            System.out.println(Thread.currentThread().getName() + ".........y" + i + "y");
        }
        return "zz";
    }

    public List<String> getStrings() {
        return strings;
    }
}

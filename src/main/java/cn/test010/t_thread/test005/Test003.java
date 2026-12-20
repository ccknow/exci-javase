package cn.test010.t_thread.test005;

public class Test003 {
    public static void main(String[] argStrings) {
        t1();
    }

    public static void t1() {
//      Person person = new Person();
//      new Thread(person).start();
//      new Thread(person).start();
//      Thread thread3 = new Thread(person);//此时线程已经创建好了，线程的名称也已经分配好了
//      thread3.start();
        // 如果接口或父类的方法没有抛出异常，所以当继承或实现接口类的方法的时候，必须要try catch处理。否则报错

//      People people = new People();
//      new Thread(people).start();
//      new Thread(people).start();

        Word word = new Word();
        new Thread(word).start();
        new Thread(word).start();
    }
}

class Person implements Runnable {
    Object object = new Object();
    private int number = 200;

    public void run() {
        while (number > 0) {
            synchronized (object) {
                if (number > 0) {
                    System.out.println(Thread.currentThread().getName() + "@@@" + number--);
                }
            }
        }
    }
}

class People implements Runnable {
    Object object = new Object();
    private int number = 200;

    public void run() {
        synchronized (object) {
            while (number > 0) {
                System.out.println(Thread.currentThread().getName() + "@@@" + number--);
            }
        }
    }
}

class Word implements Runnable {
    private int number = 200;

    public void run() {
        sys(number);
    }

    private synchronized void sys(int number) {
        while (number > 0) {
            System.out.println(Thread.currentThread().getName() + "@@@" + number--);
        }
    }
}
package cn.test010.t_thread.test004concurrent;

import java.util.concurrent.atomic.AtomicInteger;

public class T009scxf {
    public static void main(String[] args) {
        t1();
    }

    public static void t1() {
        class Product implements Runnable {
            private AtomicInteger count;

            public Product(AtomicInteger count) {
                super();
                this.count = count;
            }

            public void run() {
                while (true) {
                    if (count.get() < 10) {
                        count.incrementAndGet();
                        System.out.println("Product  " + count.get());
                        try {
                            Thread.sleep(1);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    } else {
                        Thread.yield();
                    }
                }
            }
        }

        class Customer implements Runnable {
            public Customer(AtomicInteger count) {
                super();
                this.count = count;
            }

            private AtomicInteger count;

            public void run() {
                while (true) {
                    if (count.get() > 0) {
                        count.decrementAndGet();
                        System.out.println("Customer  " + count.get());
                        try {
                            Thread.sleep(15);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    } else {
                        try {
                            this.wait();
                        } catch (InterruptedException e) {
                            // TODO Auto-generated catch block
                            e.printStackTrace();
                        }
                    }
                }
            }
        }

        AtomicInteger count = new AtomicInteger(0);
        Thread p1 = new Thread(new Product(count), "p1");
        Thread c1 = new Thread(new Customer(count), "c1");
        Thread c2 = new Thread(new Customer(count), "c2");
        Thread c3 = new Thread(new Customer(count), "c3");
        Thread c4 = new Thread(new Customer(count), "c4");
        Thread c5 = new Thread(new Customer(count), "c5");
        Thread c6 = new Thread(new Customer(count), "c6");
        Thread c7 = new Thread(new Customer(count), "c7");
        Thread c8 = new Thread(new Customer(count), "c8");
        Thread c9 = new Thread(new Customer(count), "c9");
        Thread c10 = new Thread(new Customer(count), "c10");
        p1.start();
        c1.start();
        c2.start();
        c3.start();
        c4.start();
        c5.start();
        c6.start();
        c7.start();
        c8.start();
        c9.start();
        c10.start();
    }
}

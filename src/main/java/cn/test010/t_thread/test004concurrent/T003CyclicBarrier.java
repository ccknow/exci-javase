package cn.test010.t_thread.test004concurrent;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class T003CyclicBarrier {

    public static void main(String[] args) {
        // System.out.println(TimeUnit.MILLISECONDS);
        t3();
    }

    public static void t1() {
        class Writer implements Runnable {
            private CyclicBarrier cyclicBarrier;

            public Writer(CyclicBarrier cyclicBarrier) {
                this.cyclicBarrier = cyclicBarrier;
            }

            public void run() {
                System.out.println("线程" + Thread.currentThread().getName() + "正在写入数据...");
                try {
                    Thread.sleep(1); // 以睡眠来模拟写入数据操作
                    System.out.println("线程" + Thread.currentThread().getName() + "写入数据完毕，等待其他线程写入完毕");
                    cyclicBarrier.await();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                } catch (BrokenBarrierException e) {
                    e.printStackTrace();
                }
                System.out.println("所有线程写入完毕，继续处理其他任务...");
            }
        }

        class Reader implements Runnable {
            private CyclicBarrier cyclicBarrier;

            public Reader(CyclicBarrier cyclicBarrier) {
                this.cyclicBarrier = cyclicBarrier;
            }

            public void run() {
                System.out.println("线程" + Thread.currentThread().getName() + "正在写入数据...");
                try {
                    Thread.sleep(1); // 以睡眠来模拟写入数据操作
                    System.out.println("线程" + Thread.currentThread().getName() + "写入数据完毕，等待其他线程写入完毕");
                    cyclicBarrier.await();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                } catch (BrokenBarrierException e) {
                    e.printStackTrace();
                }
                System.out.println("所有线程写入完毕，继续处理其他任务...");
            }
        }

        CyclicBarrier c = new CyclicBarrier(4);
        new Thread(new Writer(c), "w1").start();
        new Thread(new Writer(c), "w2").start();
        new Thread(new Reader(c), "r1").start();
        new Thread(new Reader(c), "r2").start();
    }

    // 如果说想在所有线程写入操作完之后，进行额外的其他操作可以为CyclicBarrier提供Runnable参数
    public static void t2() {
        class Other implements Runnable {
            public void run() {
                System.out.println("这是o");
            }
        }

        class Writer implements Runnable {
            private CyclicBarrier cyclicBarrier;

            public Writer(CyclicBarrier cyclicBarrier) {
                this.cyclicBarrier = cyclicBarrier;
            }

            public void run() {
                System.out.println("线程" + Thread.currentThread().getName() + "正在写入数据...");
                try {
                    Thread.sleep(1); // 以睡眠来模拟写入数据操作
                    System.out.println("线程" + Thread.currentThread().getName() + "写入数据完毕，等待其他线程写入完毕");
                    cyclicBarrier.await();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                } catch (BrokenBarrierException e) {
                    e.printStackTrace();
                }
                System.out.println("所有线程写入完毕，继续处理其他任务...");
            }
        }

        class Reader implements Runnable {
            private CyclicBarrier cyclicBarrier;

            public Reader(CyclicBarrier cyclicBarrier) {
                this.cyclicBarrier = cyclicBarrier;
            }

            public void run() {
                System.out.println("线程" + Thread.currentThread().getName() + "正在写入数据...");
                try {
                    Thread.sleep(1); // 以睡眠来模拟写入数据操作
                    System.out.println("线程" + Thread.currentThread().getName() + "写入数据完毕，等待其他线程写入完毕");
                    cyclicBarrier.await(2000, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                } catch (BrokenBarrierException e) {
                    e.printStackTrace();
                } catch (TimeoutException e) {
                    e.printStackTrace();
                }
                System.out.println("所有线程写入完毕，继续处理其他任务...");
            }
        }
        CyclicBarrier c = new CyclicBarrier(4, new Other());
        new Thread(new Writer(c), "w1").start();
        new Thread(new Writer(c), "w2").start();
        new Thread(new Reader(c), "r1").start();
        new Thread(new Reader(c), "r2").start();
    }

    public static void t3() {
        class Reader implements Runnable {
            private CyclicBarrier cyclicBarrier;

            public Reader(CyclicBarrier cyclicBarrier) {
                this.cyclicBarrier = cyclicBarrier;
            }

            public void run() {
                System.out.println("线程" + Thread.currentThread().getName() + "正在写入数据...");
                try {
                    Thread.sleep(5000); // 以睡眠来模拟写入数据操作
                    System.out.println("线程" + Thread.currentThread().getName() + "写入数据完毕，等待其他线程写入完毕");
                    cyclicBarrier.await(2000, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                } catch (BrokenBarrierException e) {
                    e.printStackTrace();
                } catch (TimeoutException e) {
                    e.printStackTrace();
                }
                System.out.println("所有线程写入完毕，继续处理其他任务...");
            }
        }
        CyclicBarrier c = new CyclicBarrier(3);
        new Thread(new Reader(c), "r1").start();
        new Thread(new Reader(c), "r2").start();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        new Thread(new Reader(c), "r3").start();
        // 故意让最后一个线程启动延迟，因为在前面2个线程都达到barrier之后，等待了指定的时间发现第3个线程还没有达到barrier，就抛出异常并继续执行后面的任务。
    }

}

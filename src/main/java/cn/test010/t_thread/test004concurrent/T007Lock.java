package cn.test010.t_thread.test004concurrent;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class T007Lock {
    public static void main(String[] args) {
        // long t1 = System.currentTimeMillis();
        // t1();
        // System.out.println("t1 "+(System.currentTimeMillis() - t1));
        // long t2 = System.currentTimeMillis();
        t2();
        // System.out.println("t2 "+(System.currentTimeMillis() - t2));
    }

    public static void t1() {
        // 信用卡账户，可随意透支
        class MyCount {
            private String oid; // 账号
            private Integer cash; // 账户余额

            MyCount(String oid, int cash) {
                this.oid = oid;
                this.cash = cash;
            }

            public Integer getCash() {
                return cash;
            }

            public void setCash(Integer cash) {
                this.cash = cash;
            }

            public String getOid() {
                return oid;
            }

            public String toString() {
                return "MyCount{" + "账号='" + oid + '\'' + ", 余额=" + cash + '}';
            }
        }

        class User implements Runnable {
            private String name; // 用户名
            private MyCount myCount; // 所要操作的账户
            private Integer iocash; // 操作的金额，有正负之分
            private Lock myLock; // 执行操作所需的锁对象

            User(String name, MyCount myCount, int iocash, Lock myLock) {
                this.name = name;
                this.myCount = myCount;
                this.iocash = iocash;
                this.myLock = myLock;
            }

            public void run() {
                String string;
                if (iocash > 0) {
                    string = "存款";
                } else {
                    string = "取款";
                }

                // 获取锁
                try {
                    myLock.lock();
                    Integer yue = myCount.getCash();
                    if (yue <= 0 && "取款".equals(string)) {
                        System.out.println(name + "操作{账号：" + myCount.getOid() + ",余额：" + yue + "}账户，取款金额为：" + iocash
                                + ",余额不足，交易失败");
                        return;
                    }
                    // 执行现金业务
                    // System.out.println(name + "正在操作" + myCount + "账户，" + string + "金额为" + iocash
                    // + "，当前金额为" + yue);
                    if ((myCount.getCash() + iocash) < 0) {
                        System.out.println(
                                name + "操作{账号：" + myCount.getOid() + ",余额：" + yue + "}账户失败，金额不足，取款金额：" + iocash);
                        return;
                    }
                    myCount.setCash(myCount.getCash() + iocash);
                    System.out.println(name + "操作{账号：" + myCount.getOid() + ",余额：" + yue + "}账户成功，" + string + "金额为"
                            + iocash + "，当前金额为" + myCount.getCash());
                    // 释放锁，否则别的线程没有机会执行了
                } finally {
                    myLock.unlock();
                }
            }
        }

        // 创建并发访问的账户
        MyCount myCount = new MyCount("95599200901215522", 10000);
        // 创建一个锁对象
        Lock lock = new ReentrantLock();
        // 创建一个线程池
        // ExecutorService pool = Executors.newCachedThreadPool();
        ExecutorService pool = Executors.newScheduledThreadPool(12);
        // 创建一些并发访问用户，一个信用卡
        User u1 = new User("张1", myCount, -4000, lock);
        User u2 = new User("李2", myCount, 6000, lock);
        User u3 = new User("王3", myCount, -8000, lock);
        User u4 = new User("赵4", myCount, 800, lock);
        User u5 = new User("张5", myCount, -4000, lock);
        User u6 = new User("李6", myCount, 6000, lock);
        User u7 = new User("王7", myCount, -8000, lock);
        User u8 = new User("赵8", myCount, 800, lock);
        User u9 = new User("张9", myCount, -4000, lock);
        User u10 = new User("李10", myCount, 6000, lock);
        User u11 = new User("王11", myCount, -8000, lock);
        User u12 = new User("赵12", myCount, 800, lock);
        // 在线程池中执行各个用户的操作
        pool.execute(u1);
        pool.execute(u2);
        pool.execute(u3);
        pool.execute(u4);
        pool.execute(u5);
        pool.execute(u6);
        pool.execute(u7);
        pool.execute(u8);
        pool.execute(u9);
        pool.execute(u10);
        pool.execute(u11);
        pool.execute(u12);
        // 关闭线程池
        pool.shutdown();
    }

    public static void t2() {
        // 信用卡账户，可随意透支
        class MyCount {
            private String oid; // 账号
            private Integer cash; // 账户余额

            MyCount(String oid, int cash) {
                this.oid = oid;
                this.cash = cash;
            }

            public Integer getCash() {
                return cash;
            }

            public void setCash(Integer cash) {
                this.cash = cash;
            }

            public String getOid() {
                return oid;
            }

            public String toString() {
                return "MyCount{" + "账号='" + oid + '\'' + ", 余额=" + cash + '}';
            }
        }

        class User implements Runnable {
            private String name; // 用户名
            private MyCount myCount; // 所要操作的账户
            private Integer iocash; // 操作的金额，有正负之分

            User(String name, MyCount myCount, Integer iocash) {
                this.name = name;
                this.myCount = myCount;
                this.iocash = iocash;
            }

            public void run() {
                String string;
                if (iocash > 0) {
                    string = "存款";
                } else {
                    string = "取款";
                }

                // 获取锁
                synchronized (User.class) {
                    Integer yue = myCount.getCash();
                    if (yue <= 0 && "取款".equals(string)) {
                        System.out.println(name + "操作{账号：" + myCount.getOid() + ",余额：" + yue + "}账户，取款金额为：" + iocash
                                + ",余额不足，交易失败");
                        return;
                    }
                    // 执行现金业务
                    // System.out.println(name + "正在操作" + myCount + "账户，" + string + "金额为" + iocash
                    // + "，当前金额为" + yue);
                    if ((myCount.getCash() + iocash) < 0) {
                        System.out.println(
                                name + "操作{账号：" + myCount.getOid() + ",余额：" + yue + "}账户失败，金额不足，取款金额：" + iocash);
                        return;
                    }
                    myCount.setCash(myCount.getCash() + iocash);
                    System.out.println(name + "操作{账号：" + myCount.getOid() + ",余额：" + yue + "}账户成功，" + string + "金额为"
                            + iocash + "，当前金额为" + myCount.getCash());
                }
            }
        }
        // 创建并发访问的账户
        MyCount myCount = new MyCount("95599200901215522", 10000);

        // 创建一些并发访问用户，一个信用卡
        Thread t1 = new Thread(new User("张1", myCount, -4000));//
        Thread t2 = new Thread(new User("李2", myCount, 6000));
        Thread t3 = new Thread(new User("王3", myCount, -8000));//
        Thread t4 = new Thread(new User("赵4", myCount, 800));
        Thread t5 = new Thread(new User("张5", myCount, -4000));//
        Thread t6 = new Thread(new User("李6", myCount, 6000));
        Thread t7 = new Thread(new User("王7", myCount, -8000));//
        Thread t8 = new Thread(new User("赵8", myCount, 800));
        Thread t9 = new Thread(new User("张9", myCount, -4000));//
        Thread t10 = new Thread(new User("李10", myCount, 6000));
        Thread t11 = new Thread(new User("王11", myCount, -8000));//
        Thread t12 = new Thread(new User("赵12", myCount, 800));
        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
        t6.start();
        t7.start();
        t8.start();
        t9.start();
        t10.start();
        t11.start();
        t12.start();
    }
}

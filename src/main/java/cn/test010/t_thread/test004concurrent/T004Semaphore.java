package cn.test010.t_thread.test004concurrent;

import java.util.concurrent.Semaphore;

public class T004Semaphore {
    public static void main(String[] args) {
        t1();
    }

    public static void t1() {
        class Worker implements Runnable {
            private int num;
            private Semaphore semaphore;

            public Worker(int num, Semaphore semaphore) {
                this.num = num;
                this.semaphore = semaphore;
            }

            public void run() {
                try {
                    semaphore.acquire();
                    System.out.println("工人" + this.num + "占用一个机器在生产...");
                    Thread.sleep(2000);
                    System.out.println("工人" + this.num + "释放出机器");
                    semaphore.release();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }

        Semaphore semaphore = new Semaphore(5); // 机器数目
        for (int i = 0; i < 8; i++) {
            new Thread(new Worker(i, semaphore)).start();
        }
        // 工厂有5台机器，但是有8个工人，一台机器同时只能被一个工人使用，只有使用完了，其他工人才能继续使用。
    }
}

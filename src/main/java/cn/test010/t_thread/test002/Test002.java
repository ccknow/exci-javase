package cn.test010.t_thread.test002;

import java.lang.Thread.State;

/**
 * 题目： 有一个总任务A，分解为子任务A1 A2 A3 ...， 任何一个子任务失败后要快速取消所有任务，请写程序模拟。
 * 
 */
public class Test002 {
    public static void main(String[] args) {
        task();
    }

    public static void task() {
        long start = System.currentTimeMillis();

        // 初始化任务数量
        Integer taskSize = 1000;
        Integer n = taskSize / 4;

        // 假设拆分为4个子任务A1 A2 A3 A4,每个子任务分250个工作量
        Task task = new Task(n);
        Thread a1 = new Thread(task, "a1___周总");
        Thread a2 = new Thread(task, "a2___张总");
        Thread a3 = new Thread(task, "a3___索莱尔");
        Thread a4 = new Thread(task, "a4___飞狐");

        // 设置四个线程为主线程的守护线程
        a1.setDaemon(true);
        a2.setDaemon(true);
        a3.setDaemon(true);
        a4.setDaemon(true);

        // 开始跑
        a1.start();
        a2.start();
        a3.start();
        a4.start();

        while (true) {
            if(task.getFlag() > 0) {
                System.out.println("某个线程出了异常，意外停止了");
                return;
            }
            // 如果线程都执行完毕，则退出执行
            if (State.TERMINATED.equals(a1.getState()) && 
                    State.TERMINATED.equals(a2.getState()) && 
                    State.TERMINATED.equals(a3.getState()) && 
                    State.TERMINATED.equals(a4.getState())) {
                System.out.println("任务执行完毕");
                return;
            }

            // 多线程需要控制时间，如果时间超过一分钟，则抛出异常，停止所有线程工作
            long end = System.currentTimeMillis();
            if (end - start > 60000L) {
                throw new RuntimeException("超时拉，停止所有进程");
            }
        }

    }
}

class Task implements Runnable {
    //凭借此共享变量全局通信
    private volatile Integer flag = 0;
    
    // 分配的任务数量
    private Integer taskNum;

    // 只能初始化执行，不能用set方法修改修改
    public Task(Integer taskNum) {
        this.taskNum = taskNum;
    }

    public Integer getTaskNum() {
        return taskNum;
    }
 
    public Integer getFlag() {
        return flag;
    }

    public void setFlag(Integer flag) {
        this.flag = flag;
    }

    // 执行任务，打印线程名称和序号
    @Override
    public void run() {
        for (int i = 0; i <= taskNum && this.flag ==0; i++) {
            try {
                // 为了便于观察，每个任务执行一次休息300毫秒
                Thread.sleep(30L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            // 可以在这个地方加代码，演示线程出异常，导致所有线程停止的情况
            if (i == 30) {
                this.flag ++ ;
                System.out.println(Thread.currentThread().getName() + "线程出错误，完蛋了");
            }
            
            System.out.println(Thread.currentThread().getName() + i);
        }
    }
}
package cn.test010.t_thread.test005;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

//J2SE5.0与线程相关的新特性
public class Test016 {
    public static void main(String... strings) {
        t1();
    }
    
    public static void t1() {
        NewThread n1 = new NewThread(1);
        NewThread n2 = new NewThread(2);
        NewThread n3 = new NewThread(3);

        // 创建一个执行任务的服务
        ExecutorService es = Executors.newFixedThreadPool(3);

        // 提交并执行任务,任务启动时返回了一个Future对象
        // 如果想得到任务执行的结果或者是异常可对这个Future对象进行操作
        try {
            Future f1 = es.submit(n1);
            // 获得第一个任务的结果,如果调用get方法,当前线程会等待任务执行完毕后才往下执行
            System.out.println("task1: " + f1.get());
            Future f2 = es.submit(n2);
            // 等待5秒后,再停止第二个任务,因为第二个任务进行的是无限循环
            Thread.sleep(5000);
            System.out.println("task2 cancel: " + f2.cancel(true));
            // 获取第三个任务的输出,因为执行第三个任务会引起异常
            // 所以下面的语句将引起异常的输出
            Future f3 = es.submit(n3);
            System.out.println("task3: " + f3.get());
        } catch (Exception e) {
            System.out.println(e.toString());
        }
        es.shutdown();// 立即停止任务执行服务
    }
}

class NewThread implements Callable<String> {
    private int flag = 0;

    public NewThread(int flag) {
        super();
        this.flag = flag;
    }

    @Override
    public String call() throws Exception {
        if (flag == 0) {
            return "flag = 0";
        }
        if (flag == 1) {
            while (true) {
                System.out.println("while looping...");
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    break;
                }
            }
            return "false";
        } else {
            throw new Exception("Bad flag value!");// flag不为1或0,则抛出异常
        }
    }

}
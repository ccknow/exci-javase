package cn.test005.t_exception;

/*
 * 异常重学：
 * 异常异常是程序运行过程中出现的不正常情况
 * 异常的由来：java将常见的问题封装成了对象描述，把这些描述称之为异常
 * 一种问题是严重的:Error 类，一种是不严重的类：Exception 类
 * 
 * 2.异常的处理：java提供了特有的语句进行处理：
 * try{}  //需要被检测的代码
 * catch（异常类  变量）{处理异常的代码}
 * finally{}  一定会执行的语句
 */
class Demo2 {
    int div(int a, int b) {
        return a / b;
    }
}

public class Test002 {
    public static void main(String[] args) {
        Demo2 d = new Demo2();
        try {
            sop(d.div(4, 0)); // java.lang.ArithmeticException: / by zero
        }

        catch (Exception e)// 没有问题的话，catch(){}是不会处理的
        {
            System.out.println("除数不可以为0");
            // sop( e.getMessage()); //异常信息
            // sop(e.toString()); // 异常类名+异常信息
            // e.printStackTrace(); 异常类名+异常信息+异常出现的位置
            // 其实jvm默认的异常处理机制就是调用printStackTrace()打印异常在堆栈的跟踪信息
        }
        System.out.println("啦啦啦"); // 异常处理完继续执行
    }

    public static void sop(Object obj) {
        System.out.println(obj);
    }

}

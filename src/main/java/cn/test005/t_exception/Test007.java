package cn.test005.t_exception;

/*
 * 函数内抛异常，函数上必须得声明
 * 如果不需要声明，那么一定是一个runtimeException
 * RuntimeException抛出的时候，函数上可以不声明  编译可以通过
 * Exception中有一个特殊的子类异常：运行时异常
 * 声明了该RuntimeException异常，调用者可以不用处理 编译可以通过
 * 之所以不用在函数上声明，是因为不需要让调用者处理
 * 当该异常发生，希望程序停止，因为在运行中，出现了无法继续的情况，希望程序停止
 * 
 * 自定义异常时：如果该异常的发生，无法再继续进行运算，就让自定义异常继承RuntimeException
 * 异常分为两类：
 * 1、编译时被检测的异常   程序出现异常时，还能继续执行 Exception
 * 2、编译时不被检测的异常     -----运行时异常，RuntimeException以及其子类
 * 程序出现异常时，要停止程序。需要调用者自己处理，
 */

class Demo7 {
    int div(int a, int b) {
        if (b == 0)
            throw new ArithmeticException("被0除了");
        return a / b;
    }
}

public class Test007 {
    public static void main(String[] args) {
        Demo7 d = new Demo7();
        int x = d.div(81, 0);
        System.out.println("x=" + x);
        System.out.println("over");
    }
}

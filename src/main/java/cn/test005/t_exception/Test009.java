package cn.test005.t_exception;

/*
 * 异常：
 * java程序在运行时期发生的一些不正常情况
 * java将异常封装成了对象。
 * 需要定义类来描述这些问题：
 * 这个体系中的特点：体系中所有的类和对象都有可抛性，可抛性是指可以被throw和throws关键字操作
 * Throwable  
 *         |--Error：一般不编写代码进行处理
 *         |--Exception：可以编写针对性代码处理
 * throws 和 throw 的区别：
 * 
 * throws用来声明问题
 * throw用来抛出问题对象
 *         
 *         
 */
public class Test009 {
    public static void main(String argp[])// throws
                                            // Exception//main不做捕获处理，直接继续声明抛出
    {
        int[] arr = new int[4];
        /*
         * System.out.println(arr[5]); 运行事情发生异常，没有下标为5的角标。
         * ArrayIndexOutOfBoundsException
         */
        Demo9 d = new Demo9();
        try {
            int num = d.div(5, 0);
            System.out.println("num=" + num);
        } catch (Exception e)// 相当于：Exception e = new ArithmeticException();
        {
            System.out.println("不可以被0除");
            // System.out.println(e.toString());//默认可以写成System.out.println(e)
            System.out.println(e.getMessage());
            // e.printStackTrace();//异常名称，信息，出现的位置

            /*
             * 详细程度： 1、e.getMessage() 2、e.toString() === e
             * 3、e.printStackTrace(); 其实JVM默认的异常处理机制，就是
             * 在调用printStackTrace()方法，打印异常堆栈的跟踪信息。
             */
        }

        /*
         * 次处发生异常后，程序中断，没有往下执行
         */

        System.out.println("over");
    }
}

/*
 * 异常捕获的专用语句： try { 可能出现异常的语句 } catch(异常类 变量) { 处理异常的代码；（处理方式） } finally {
 * 一定会执行的语句 }
 */
class Demo9 {
    int div(int a, int b) throws Exception // 通过throws关键字进行声明。有可能会出现问题
    {
        return a / b;
        /*
         * java将常见的运行时期的错误封装成了类，在这个地方，发生了java已经定义好的异常：ArithMeticException 此时，程序
         * 默认的情况下，创建其一个对象 new ArithMeticException(); 调用自动抛出机制，将异常抛给调用函数
         * div(5,0)没有处理，将异常抛给了JVM JVM有默认的处理方式：将发生问题的名称，信息，位置打印在控制台上
         */
    }
}

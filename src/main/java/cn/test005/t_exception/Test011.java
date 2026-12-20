package cn.test005.t_exception;

/*
 * 出现异常的处理情况：
 * 1、抛出异常
 * 2、捕获处理异常
 * 
 * 对多异常的处理：
 * 1、声明异常时，建议声明更为具体的异常，这样处理的可以更具体
 * 2、对方有几个异常，就应该有几个catch块，不要定义多余的catch块
 * 4、如果多个catch块中的异常出现继承关系，父类异常catch块放在最下面
 * 5、建议在进行catch处理时，catch中一定要具体处理方式，不要简单的定义一句：e.printStackTrace()
 *    也不要简单的书写一条输出语句；
 * 6、函数一旦出现异常，这个函数已经结束了。
 */

public class Test011 {
    public static void main(String argp[])// throws
                                            // Exception//main不做捕获处理，直接继续声明抛出
    {
        Demo11 d = new Demo11();
        try {

            int num = d.div(6, 0);
            System.out.println("num=" + num);
        }
        /*
         * catch(Exception e) { System.out.println("哈哈  "+e.toString()); }
         */

        catch (ArithmeticException e) {
            System.out.println("除数不能为0  " + e.toString());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("数组下标越界  " + e.toString());
        }

        System.out.println("over");
        /*
         * 抛出异常的执行步骤： d.div(5,0) 执行int div(int a,int b), int div(int a,int
         * b),抛出异常，到d.div(5，0) d.div(5.0)抛出异常到main()方法 main()方法抛出异常到JVM
         * JVM用默认的处理方式处理
         */
    }
}

class Demo11 {
    int div(int a, int b) throws ArithmeticException,
            ArrayIndexOutOfBoundsException // 通过throws关键字进行声明。有可能会出现问题
    // 必须进行处理，要么捕捉，要么抛出
    // 在函数上声明异常，让调用者必须处理异常。提高了代码的安全性
    {
        int[] arr = new int[a];
        System.out.println(arr[5]);
        return a / b;

    }
}

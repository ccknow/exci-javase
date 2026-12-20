package cn.test005.t_exception;

/*
 * 多异常处理：
 * 声明异常时，建议声明更为具体的异常。
 * 对方声明了几个异常，就对应有几个catch(){}块
 * 如果多个catch异常有继承关系，那么，父类异常catch(){}放在最下面
 * 不要定义多余的catch（）｛｝块
 * 建议进行catch()处理时，catch一定要定义具体的处理方式，不要简单的定义一句
 * e.printStackTrace(),也不要简单的输出一条输出语句
 */
public class Test004 {
    public static void main(String[] args) {
        Demo4 d = new Demo4();
        try {
            d.vid(4, 0);
        }
        // 捕捉异常的规则：调用的方法抛出了几个异常，就catch()几个异常
        // 或者只catch一个异常：Exception e
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("发生角标越界异常");
            e.printStackTrace();
            System.out.println("角标异常显示结束");
        } catch (ArithmeticException e) {
            System.out.println("除数为0异常");
            e.printStackTrace();
            System.out.println("除数为0异常显示结束");
        }
        System.out.println("over");

    }

}

class Demo4 {
    // 当设计一个功能模块 时候，模块有可能会出现异常。那么就应该在设计的时候声明异常。
    // 在功能上通过throws的关键字声明了该功能

    public int vid(int a, int b) throws ArithmeticException,
            ArrayIndexOutOfBoundsException// throws Exception
    // 其实这样抛异常并不好，因为不具体，很模糊。编程的时候倡导明确异常的种类，或形式。这样让调用者也容易看懂
    {
        int[] arr = new int[a];
        System.out.println(arr[a]);
        return a / b;
    }
}

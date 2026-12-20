package cn.test005.t_exception;

/*
 * 项目中会有特殊问题，
 * 这些额外问题没有被java描述，封装
 * 所以这些问题可以按照java封装的思想，将特有问题进行自定义异常封装
 * 
 * 如何写自己的异常信息呢？
 * 父类Exception把异常信息都完成了，所以，只需要在自定义异常类的构造方法里面加上
 * super("异常信息");即可
 * 那么系统会自动调用getMessage()方法获取自定义的异常信息
 * 
 * 自定义异常必须是自定义类继承Exception
 * 注意：为何不继承Throwable  而继承Exception呢
 * 原因：异常体系有一个特点：
 * 因为异常类和异常对象都需要被抛出。
 * 他们都具备可抛性，这个可抛性是Throwable体系中的独有特点，只有这个体系中的类和对象才可以被throws 和throw操作
 * 这两个关键字有局限性
 * 只能当类继承自throwable   Exception  Errow类的时候才能被抛出
 * throw和throws的区别：
 * throws使用在函数上
 * throw是使用在函数内
 * throws后面跟的是异常类，可以跟多个
 * throw跟的是异常对象
 */
class FuShuException6 extends Exception {
    private static final long serialVersionUID = 1L;
    private int value;
    //private String message;

    FuShuException6(String message, int b) {
        super(message);
        value = b;
    }

    int value() {
        return value;
    }

}

class Demo6 {
    int div(int a, int b) throws FuShuException6 {
        if (a < 0 || b < 0)
            throw new FuShuException6("数据不能小于0", b);// 手动通过throws抛出一个自定义异常对象

        return a / b;
    }
}

public class Test006 {
    public static void main(String[] args) {
        Demo6 d = new Demo6();
        try {
            int x = d.div(5, -5);
            System.out.println("x=" + x);
        } catch (FuShuException6 e) {
            System.out.println(e.toString());
            System.out.println("除数或被除数不可以为0" + e.value());
        }
        System.out.println("程序结束");
    }
}

/*
 * 此题结果只有异常名称，没有异常信息，因为自定义异常没有自定义信息 如何定义异常信息呢？ 可以在异常的构造函数中定义：
 * 详情请见：Exception_demo4
 */

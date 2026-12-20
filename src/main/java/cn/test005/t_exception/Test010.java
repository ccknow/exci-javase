package cn.test005.t_exception;

/*
 * 自定义异常：
 * 项目中会出现各种各样的问题：
 * 而这些问题没有被java描述封装，所以针对这特有问题可以按照java封装的思想。
 * 将特有的问题，进行自定义的异常封装。
 * 
 * 需求，在本程序中，对于除数是负数也视为是错误的，是无法进行运算的。
 * 那么就需要对这个问题进行自定义描述
 * 
 * 当在函数内部出现了throw抛出异常对象，那么就必须要给对应的处理都工作
 * 要么在内部try{}catch(){}
 * 要么在函数上声明，让调用者处理。
 * 
 * 一般情况在函数内出现异常，函数上一要声明出来
 * 发现打印的结果只有异常的名称，却没有异常的信息
 * 因为自定义异常没有定义异常信息
 * 如何定义异常信息？
 * 
 */
class FuShuException10 extends Exception {
    private String mas;

    FuShuException10(String mas) {
        this.mas = mas;
    }

    public String getMessage() {
        return mas;
    }
}

class Demo10 {
    int div(int a, int b) throws FuShuException10 {
        if (b < 0) {
            throw new FuShuException10("出现了除数是负数的情况");// 手动通过throw关键字抛出一个自定义异常对象
        }

        return a / b;
    }
}

public class Test010 {
    public static void main(String args[]) {
        Demo10 d = new Demo10();
        try {
            int x = d.div(4, -1);
            System.out.println("x=" + x);
        } catch (FuShuException10 e) {
            System.out.println(e.toString());
            System.out.println("出现负数了");
        }
        System.out.println("over");
    }
}

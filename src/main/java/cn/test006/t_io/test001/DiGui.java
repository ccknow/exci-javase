package cn.test006.t_io.test001;
//递归的实现。用方法来调用方法自身
//用递归先判断结束条件
public class DiGui {
    public static void main(String[] args) {
        System.out.println(test1(10));
    }

    // 递归斐波那契数列
    public static int test1(int number) {
        // 阶乘必须是
        if (number < 1) {
            System.out.print("不存在    ");
            return -1;
        }

        if (number == 1)
            return 0;
        if (number == 2)
            return 1;
        else
            return test1(number - 1) + test1(number - 2);
    }

    // 递归阶乘
    public static int test2(int number) {
        if (number < 0) {
            System.out.print("此阶乘不存在    ");
            return 0;
        }

        if (number == 0 || number == 1)
            return 1;
        else
            return test2(number - 1) * number;
    }
}

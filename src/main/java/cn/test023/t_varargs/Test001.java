package cn.test023.t_varargs;

public class Test001 {
    public static void main(String[] args) {
        /*
         * 形参格式：类型...变量名 实际参数：个数不定
         */
        int[] i = { 1, 2, 3, 4, 5 };
        /*
         * 当实参为数组的时候，数组会被打散，以多个参数的形式进行赋值 当参数中有若干个其他参数，可变参数必须放置在参数列表的最后一个 sum2(int n ,
         * int t , int... m)
         * 
         * sum1(int... t) 和 sum1(int[] t)是同一个方法，不能共存，不是重载！！！
         */
        sum1(i);// 15
        sum1(1, 2, 3, 4, 5, 6);// 21
        sum2(1, 2, 3, 4, 5, 6);// 18
    }

    public static void sum1(int... t) {
        int sum = 0;
        for (int i = 0; i < t.length; i++) {
            sum = sum + t[i];
        }
        System.out.println(sum);
    }

    public static void sum2(int n, int t, int... m) {
        int sum = 0;
        for (int i = 0; i < m.length; i++) {
            sum = sum + m[i];
        }
        System.out.println(sum);
    }
}

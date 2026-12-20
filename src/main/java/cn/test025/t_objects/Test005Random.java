package cn.test025.t_objects;

import java.util.Arrays;
import java.util.Random;

public class Test005Random {
    public static void main(String[] args) {
        test006();
    }

    public static void test001() {
        Random r1 = new Random();
        byte[] bytes = new byte[5];
        System.out.println(Arrays.toString(bytes));
        System.out.println(r1.nextInt(100));// [0,100) 包括0，不包括100
        System.out.println(r1.nextInt()); // int的范围内
        System.out.println(r1.nextBoolean());// true 或false
        System.out.println(r1.nextDouble());// [0.0,1.0) 之间
        System.out.println(r1.nextFloat());// [0.0,1.0] 之间
        System.out.println(r1.nextLong());// long的范围内
        r1.nextBytes(bytes);
        System.out.println(Arrays.toString(bytes));
    }

    // 取余，用%来得到正数
    public static void test002() {
        Random r1 = new Random();
        for (int i = 0; i < 10; i++) {
            int x = r1.nextInt() % 10;
            System.out.println(Math.abs(x));
        }
    }

    /*
     * 如果2个Random对象使用相同的种子（比如都是100），并且以相同的顺序调用相同的函数，
     * 那它们返回值完全相同。如下面代码中两个Random对象的输出完全相同
     */
    public static void test003() {
        Random random1 = new Random(100);
        System.out.println(random1.nextInt());
        System.out.println(random1.nextFloat());
        System.out.println(random1.nextBoolean());
        System.out.println(" Gaussian:" + random1.nextGaussian());

        Random random2 = new Random(100);
        System.out.println(random2.nextInt());
        System.out.println(random2.nextFloat());
        System.out.println(random2.nextBoolean());
        System.out.println(" Gaussian:" + random2.nextGaussian());

    }

    public static void test004() {
        long lo = System.currentTimeMillis();
        Random random1 = new Random();
        System.out.println(random1.nextInt());
        System.out.println(random1.nextFloat());
        System.out.println(random1.nextBoolean());
        Random random2 = new Random(lo);
        System.out.println(random2.nextInt());
        System.out.println(random2.nextFloat());
        System.out.println(random2.nextBoolean());
    }

    //
    public static void test005() {
        long lo = System.currentTimeMillis();
        Random random1 = new Random();
        System.out.println(random1.nextInt());
        System.out.println(random1.nextFloat());
        System.out.println(random1.nextBoolean());
        Random random2 = new Random(lo);
        System.out.println(random2.nextInt());
        System.out.println(random2.nextFloat());
        System.out.println(random2.nextBoolean());
    }

    // Math类中的random()方法
    public static void test006() {
        // 得到double数值[0.0,1.0)
        double d1 = Math.random();
        System.out.println(d1);

        // 0-10之间的随机数
        System.out.println((int) (Math.random() * 10));

        /*
         * 产生Min-Max之间的数字 实现原理： Math.round(Math.random()*(Max-Min)+Min)
         */
        // 产生1000到9999的随机数
        long temp;// 不能设定为int,必须设定为long
        temp = Math.round(Math.random() * (9999 - 1000) + 1000);
        System.out.println(temp);
    }
}

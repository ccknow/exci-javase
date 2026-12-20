package cn.test005.t_exception;

class Test001 {

    public static void main(String[] args) {
        t1();
    }

    public static void t1() {
        try {
            func();
            System.out.println("A");
        } catch (Exception e) {
            System.out.println("C");
        }
        System.out.println("D");
    }

    public static void t2() {
        // 测试方法中不能抛异常，要用try catch
        Throwable tx = null;
        int a = 1, b, c;
        try {
            a = 10;
            b = 0;
            c = a / b;
            a = 7;
        } catch (Exception ex) {
            System.out.println("不能为0");
        }

        System.out.println("执行了");
        System.out.println(a);

        int[] a1 = {};
        int[] a2 = null;
        System.out.println(a1.length);
        System.out.println(a2.length);
    }

    public static void func() {
        try {

        } finally {
            System.out.println("B");
        }
    }

}

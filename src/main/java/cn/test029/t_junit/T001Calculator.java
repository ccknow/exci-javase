package cn.test029.t_junit;

public final class T001Calculator {
    public static void main(String[] args) throws Exception {
        t1();
    }
    
    public static void t1() throws Exception {
        T001Calculator ca = new T001Calculator();
        System.out.println(ca.add(10, 2));
        System.out.println(ca.subtract(10, 2));
        System.out.println(ca.multiply(10, 2));
        System.out.println(ca.divide(10, 0));
    }
    
    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int divide(int a, int b) throws Exception{
        // 测试方法中不能抛异常，要用try catch
        if (b == 0) {
            throw new Exception("除数不能为0！");
        }
        return a / b;
    }

    

}

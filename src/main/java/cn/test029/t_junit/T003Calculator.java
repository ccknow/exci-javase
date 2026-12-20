package cn.test029.t_junit;

public class T003Calculator {
    public static void main(String[] args) throws Exception {
        t1();
    }
    
    public static void t1() throws Exception {
        T003Calculator ca = new T003Calculator();
        ca.divide(2, 0);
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

    public int divide(int a, int b) throws Exception {
        if (0 == b) {
            throw new Exception("除数不能为0");
        }
        return a / b;
    }
}

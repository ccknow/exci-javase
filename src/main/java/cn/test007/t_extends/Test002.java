package cn.test007.t_extends;

public class Test002 {
    public static void main(String argv[]) {
        t1();
    }
    
    public static void t1() {
        Test002A a;
        Test002B b = new Test002B();
        b.fun1();
        a = b;
        a.fun1();
    }
}

class Test002A {
    void fun1() {
        System.out.println(fun2());
    }

    int fun2() {
        return 123;
    }
}

class Test002B extends Test002A {
    int fun2() {
        return 456;
    }
}
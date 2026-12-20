package cn.test025.t_objects.classLoader.test001;

public class Child extends Parent {
    static {
        System.out.println("Child类静态代码块1");
    }

    static {
        System.out.println("Child类静态代码块2");
    }

    {
        System.out.println("Child类构造代码块1");
    }

    private Delegete t1 = new Delegete("Child类成员变量t1");

    {
        System.out.println("Child类构造代码块2");
    }

    public Child() {
        super("子类调用父类带参构造方法");
        System.out.println("Child类构造方法");
    }

    public static void main(String[] args) {
        System.out.println("程序进入了main方法");
        Child c = new Child();
        System.out.println("**********************************");
        Child c2 = new Child();
    }

    private static Delegete t2 = new Delegete("Child类静态变量t2");
}

class Delegete {
    static {
        System.out.println("Delegete类的静态代码块");
    }

    public Delegete(String s) {
        System.out.println("Delegete类的构造方法   " + s);
    }

    {
        System.out.println("Delegete类的构造代码块");
    }
}

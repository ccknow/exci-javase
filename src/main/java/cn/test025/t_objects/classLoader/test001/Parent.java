package cn.test025.t_objects.classLoader.test001;

public class Parent {
    {
        System.out.println("Parent的构造代码块1");
    }
    static// 加载时执行，只会执行一次
    {
        System.out.println("Parent类静态代码块1");
    }
    private Delegete d1 = new Delegete("Parent成员变量d1");
    private static Delegete d2 = new Delegete("Parent静态变量d2");

    Parent() {
        System.out.println("Parent无参构造方法");
    }

    public Parent(String name) {
        System.out.println("Parent带参数构造方法  " + name);
    }

    private Delegete d3 = new Delegete("Parent成员变量d3");

    {
        System.out.println("Parent的构造代码块2");
    }
    static// 加载时执行，只会执行一次
    {
        System.out.println("Parent类静态代码块2");
    }
}

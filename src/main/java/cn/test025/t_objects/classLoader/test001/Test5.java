package cn.test025.t_objects.classLoader.test001;

class Parent2 {
    static int a = 3;
    static {
        System.out.println("Parent2的静态代码块");
    }
}

class Child2 extends Parent2 {
    static int b = 4;
    static {
        System.out.println("Child2的静态代码块");
    }
}

public class Test5 {
    static {
        System.out.println("Test5的静态代码块");
    }

    public static void main(String args[]) {
        // 声明实例变量不会对类进行初始化
        Parent2 parent2;
        System.out.println("---------");
        // 对父类的“主动使用”不会导致其子类被初始化
        parent2 = new Parent2();
        System.out.println(Parent2.a);
        /*
         * 只有当访问的静态变量是本类里面的时，才会对本类初始化。 如皋是继承父类的静态变量，则不会对本类初始化
         */
        System.out.println(Child2.b);
    }
}

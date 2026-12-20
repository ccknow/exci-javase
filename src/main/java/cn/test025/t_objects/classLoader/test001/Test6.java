package cn.test025.t_objects.classLoader.test001;

class Parent3 {
    static int a = 3;
    static {
        System.out.println("Parent3的静态代码块");
    }

    static void toDo() {
        System.out.println("Parent3的方法toDo");
    }
}

class Child3 extends Parent3 {
    static {
        System.out.println("Child3的静态代码块");
    }
}

public class Test6 {
    public static void main(String[] args) {
        /*
         * 因为静态变量a和静态方法toDo()都是定义在类Parent3的里面， 引用他们不会加载其子类
         */
        System.out.println(Child3.a);
        Child3.toDo();
    }
}

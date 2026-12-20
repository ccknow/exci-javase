package cn.jdk8.interfc;
public interface T001Demo1{
    static int a =5;
    final int b = 20;
    public Integer getAge(String name);
    default void defaultMethod(){
        System.out.println("demo1 defalut 方法");
    }

    public static void staticMethod(){
        System.out.println("static 方法");
    }
}

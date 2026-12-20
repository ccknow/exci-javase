package cn.test025.t_objects.classLoader.test002;

public class Dog {
    public Dog() {
        System.out.println("Dog的类加载器是：" + this.getClass().getClassLoader());
    }
}

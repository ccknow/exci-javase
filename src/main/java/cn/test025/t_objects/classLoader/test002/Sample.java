package cn.test025.t_objects.classLoader.test002;

public class Sample {
    public int v1 = 1;

    public Sample() {
        System.out.println("Sample的加载器是：" + this.getClass().getClassLoader());
        new Dog();
    }
}

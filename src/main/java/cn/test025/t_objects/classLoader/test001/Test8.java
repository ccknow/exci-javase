package cn.test025.t_objects.classLoader.test001;

public class Test8 {
    public static void main(String[] args) {
        ClassLoader classLoader = ClassLoader.getSystemClassLoader();
        // 打印类加载器
        System.out.println(classLoader);
        while (null != classLoader) {
            // 递归遍历当前加载器的所有父加载器
            classLoader = classLoader.getParent();
            System.out.println(classLoader);
        }
    }
}

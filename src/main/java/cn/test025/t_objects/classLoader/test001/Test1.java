package cn.test025.t_objects.classLoader.test001;

public class Test1 {
    public static void main(String[] args) throws Exception {
        Class clazz = Class.forName("java.lang.String");
        // 输出：null根类加载器Bootstrap是无法访问的，如果访问它，结果是null
        // 可以看出java.lang.String是由根加载器加载的
        System.out.println(clazz.getClassLoader());
        Class clazz2 = Class.forName("cn.itcast.classloader.C");
        // 输出sun.misc.Launcher$AppClassLoader@19821f
        // C类是由自己定义的，由系统加载器（AppClassLoader）加载
        System.out.println(clazz2.getClassLoader());
    }
}

class C {

}
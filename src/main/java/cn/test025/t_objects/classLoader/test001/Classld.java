package cn.test025.t_objects.classLoader.test001;

public class Classld {
    public static void main(String[] args) throws Exception {
        ClassLoader loader = ClassLoader.getSystemClassLoader();
        Class<?> clazz = loader.loadClass("cn.test025.t_objects.classLoader.part001.CL");
        System.out.println("-------------");
        
        //初始化参数指定的类，并且返回此类对应的Class 对象
        clazz = Class.forName("cn.test025.t_objects.classLoader.part001.CL");
    }
}

class CL {
    static {
        System.out.println("CL类的静态代码块");
    }
}

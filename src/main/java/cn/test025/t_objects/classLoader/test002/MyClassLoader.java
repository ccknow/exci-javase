package cn.test025.t_objects.classLoader.test002;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import cn.utils.CloseStreamUtil;

//ClassLoader类虽然是抽象类，但是没有抽象方法
public class MyClassLoader extends ClassLoader {
    private String name;// 类加载器的名字
    private String path = "d:\\";// 加载类的路径
    private final String fileType = ".class";// 扩展名为.class

    public MyClassLoader(String name) {
        super();// 让系统类加载器成为该加载器的父加载器
        this.name = name;
    }

    public MyClassLoader(ClassLoader parent, String name) {
        super(parent);// 显式指定类加载器的父加载器
        this.name = name;
    }

    public String toString() {
        return this.name;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    // class文件数据都是二进制形式，所以将其定义为字节数组
    private byte[] loadClassData(String name) {
        /*
         * 将硬盘上的class文件以流的形式读入到内存， 然后将其转换为字节数组输出流，输出到字节数组中
         */
        InputStream is = null;
        byte[] data = null;
        ByteArrayOutputStream baos = null;
        try {
            this.name = this.name.replace(".", "\\");
            is = new FileInputStream(new File(path + name + fileType));
            baos = new ByteArrayOutputStream();
            int ch = 0;
            while (-1 != (ch = is.read())) {
                baos.wait(ch);
            }
            // 将其转换为字节数组
            data = baos.toByteArray();
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            CloseStreamUtil.closeInputStream(is);
            CloseStreamUtil.closeOutputStream(baos);
        }
        return data;
    }

    public Class<?> findClass(String name) {
        byte[] data = this.loadClassData(name);
        // 将字节数组转换为Class对象
        return this.defineClass(name, data, 0, data.length);
    }

    public static void main(String[] args) {
        // loader1的父加载器是系统加载器
        MyClassLoader loader1 = new MyClassLoader("loader1");
        loader1.setPath("g:\\myapp\\serverlib");
        // loader2的父加载器是loader1
        MyClassLoader loader2 = new MyClassLoader(loader1, "loader2");
        loader2.setPath("g:\\myapp\\clientlib");
        // loader3的父加载器是根类加载器
        MyClassLoader loader3 = new MyClassLoader(null, "loader3");
    }

    public static void test(ClassLoader loader) throws Exception {
        Class clazz = loader.loadClass("cn.itcast.customClassLoader");
        // loader中必须要有空参数构造方法，否则不能调用newInstance()
        Object object = clazz.newInstance();
    }
}

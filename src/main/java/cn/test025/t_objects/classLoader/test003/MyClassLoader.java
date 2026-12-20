package cn.test025.t_objects.classLoader.test003;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import cn.utils.CloseStreamUtil;

//ClassLoader类虽然是抽象类，但是没有抽象方法
public class MyClassLoader extends ClassLoader {
    private String name;// 类加载器的名字
    private String path = "g:\\";// 加载类的路径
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

    // 自定义类加载器必须要重写findClass方法，由自定义加载器对象自动调用
    public Class<?> findClass(String name) {
        byte[] data = this.loadClassData(name);
        // 将字节数组转换为Class对象
        return this.defineClass(name, data, 0, data.length);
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
            // 加载器可能带有包名，需要将包名转换为路径名
            this.name = this.name.replace(".", "\\");
            // 将要加载的类转换为输入流
            is = new FileInputStream(new File(path + name + fileType));
            baos = new ByteArrayOutputStream();
            int ch = 0;
            while (-1 != (ch = is.read())) {
                baos.write(ch);
            }
            // 将输入流转换为字节数组
            data = baos.toByteArray();
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            CloseStreamUtil.closeInputStream(is);
            CloseStreamUtil.closeOutputStream(baos);
        }
        return data;
    }

    public static void main(String[] args) throws Exception {
        // loader1的父加载器是系统加载器
        MyClassLoader loader1 = new MyClassLoader("loader1");
        // 将自定义类加载器loader1加载路径设置为g:\myapp\serverlib\
        loader1.setPath("g:\\myapp\\serverlib\\");
        // loader2的父加载器是loader1
        MyClassLoader loader2 = new MyClassLoader(loader1, "loader2");
        // 将自定义类加载器loader2加载路径设置为g:\myapp\clientlib\
        loader2.setPath("g:\\myapp\\clientlib\\");
        // loader3的父加载器是根类加载器
        MyClassLoader loader3 = new MyClassLoader(null, "loader3");
        // 将自定义类加载器loader3加载路径设置为g:\myapp\otherlib\
        loader3.setPath("g:\\myapp\\otherlib\\");
        // 用loader2作为加载器
        test(loader2);
        // 用loader3作为加载器
        test(loader3);
    }

    public static void test(ClassLoader loader) throws Exception {
        Class clazz = loader.loadClass("Sample");
        // loader中必须要有空参数构造方法，否则不能调用newInstance()
        Object object = clazz.newInstance();
    }
}

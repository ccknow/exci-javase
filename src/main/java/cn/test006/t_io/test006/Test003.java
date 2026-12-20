package cn.test006.t_io.test006;

import java.io.IOException;
import java.io.RandomAccessFile;

import cn.utils.CloseStreamUtil;

public class Test003 {

    // RandomAccessFile:随机读写
    public static void main(String[] args) throws IOException {

        /*
         * RandomAccessFile: 1,既可以读取，有可以写入。 2,只对文件操作。
         * 3,内部维护了一个大型的byte数组，将字节输入流和字节输出流进行封装。
         * 4,通过索引的方式对数组中的元素进行操作，获取和设置索引的方法是getFilePointer,seek。
         * 5,随机的访问的原理：就是通过操作索引的方法对指针进行自定义的指定位置来进行读写。
         * 
         * 对于被随机读取的数据最好有规律。
         */

        // writeFile();
        readFile();
    }

    public static void writeFile() throws IOException {

        // 1，创建随机访问文件的对象。 文件不存在，会创建，文件存在，不创建。
        RandomAccessFile raf = new RandomAccessFile("temp\\raf.txt", "rw");

        // 2,将数据写入到文件中。姓名，年龄。
        // raf.write("张三".getBytes());
        // raf.writeInt(97);
        // raf.write("李四".getBytes());
        // raf.writeInt(99);
        System.out.println(raf.getFilePointer());

        // raf.seek(16);//指定位置。随机写入。

        raf.write("赵六".getBytes());
        raf.writeInt(108);
        CloseStreamUtil.autoClose(raf);
    }

    public static void readFile() throws IOException {

        RandomAccessFile raf = new RandomAccessFile("temp\\raf.txt", "r");

        // 想要获取王五的信息。
        raf.seek(8 * 1);

        byte[] buf = new byte[4];
        raf.read(buf);
        String name = new String(buf);
        System.out.println("name=" + name);

        int age = raf.readInt();
        System.out.println("age=" + age);
        CloseStreamUtil.autoClose(raf);
    }

    private static void test3() throws Exception {
        People p = new People(1, "hello", 5.42);

        RandomAccessFile raf = new RandomAccessFile("test.txt", "rw");

        p.write(raf);

        People p2 = new People();

        raf.seek(0); // 让读的位置重回到文件开头

        p2.read(raf);

        System.out.println(p2.getId() + ", " + p2.getName() + ", "
                + p2.getHeight());
    }
}

class People {
    int id;

    String name;

    double height;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public People() {

    }

    public People(int id, String name, double height) {
        this.id = id;
        this.name = name;
        this.height = height;
    }

    public void write(RandomAccessFile raf) throws Exception {
        raf.writeInt(this.id);
        raf.writeUTF(this.name);
        raf.writeDouble(this.height);
    }

    public void read(RandomAccessFile raf) throws Exception {
        this.id = raf.readInt();
        this.name = raf.readUTF();
        this.height = raf.readDouble();
    }

}

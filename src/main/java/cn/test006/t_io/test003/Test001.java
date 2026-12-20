package cn.test006.t_io.test003;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import cn.utils.CloseStreamUtil;

public class Test001 {
    public static void main(String[] args) {

    }

    public static void method1() throws IOException {
        char[] c = { 'h', 'j', 'k', 'l', 'g' };
        FileWriter fw = new FileWriter("H:\\IO.txt");
        fw.write("zzzzz");
        fw.flush();
        fw.write("12345", 1, 3);
        fw.flush();
        fw.write(c);
        fw.write(c, 3, 1);
        fw.flush();
        CloseStreamUtil.closeWriter(fw);
    }

    public static void method2() {
        FileReader fr = null;
        try {
            fr = new FileReader("H:/prin99.java");
            int ch = 0;
            while ((ch = fr.read()) != -1) {
                System.out.print((char) ch);
            }
        } catch (Exception e) {
            System.out.println(e.toString());
        } finally {
            CloseStreamUtil.closeReader(fr);
        }

    }

    public static void method3() {
        char[] c = { '2', '3', '4', '5', '6' };
        FileWriter fw = null;
        try {
            fw = new FileWriter("H:/IO2.txt");
            fw.write("zzzzz");
            fw.flush();
            fw.write("yyyyy", 2, 1);
            fw.write(c);
            fw.write(c, 2, 2);
            fw.write(99);
        } catch (Exception e) {
            System.out.println(e.toString());
        } finally {
            CloseStreamUtil.closeWriter(fw);
        }
    }

    public static void method4() {
        FileWriter fw = null;
        try {
            fw = new FileWriter("h:\\IO3.txt");
            fw.write("yyyyyyyyyy\r\nggggggggggggg");
            fw.flush();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            CloseStreamUtil.closeWriter(fw);
        }
    }

    public static void test5() {
        /*
         * 用来处理设备之间的数据传输 输入流，输出流 字节流，字符流 美国信息标准交换码，ASCII GB2312 GB2312扩容后GBK
         * 各个国家的文字集合UNICODE， unicode 两个字节表示，16个二进制位
         * 优化之后的新码表UTF-8，UTF-8的机制是能用1个字符就用1个， 超过的用2个，再超过的用3个。字符流和字节流 字节流两个基类：
         * InputStream OutputStream 字节流两个基类：Reader Writer
         */
        FileWriter fw = null;
        try {
            fw = new FileWriter("d:\\demo.txt");
            // 创建一个FileWriter对象，该对象被初始化就必须要有被操作的文件
            // 可以在硬盘上创建一个文件，能指定硬盘路径，也能用相对路径，如果目录下有同名文件，将被覆盖
            fw.write("wocaonimabi");
            fw.flush();
        } catch (Exception e) {
            System.out.println(e.toString());
        } finally {
            // if(fw!=null)
            // 开几个流对象就得关闭几次，要分别去关
            CloseStreamUtil.closeWriter(fw);
        }
    }

    public static void test6() throws Exception {
        // 对已有文件的续写：
        // 如果demo不存在就就创建，存在就不创建了
        // \r\n才代表window环境下的换行
        FileWriter fw2 = new FileWriter("d:\\io\\demo.txt", true);
        // write() 参数可以是字符串，字符数组，切割长度的字符串，切割长度的字符数组
        // fw2.write("    \r\nxxx");
        char[] c = { '2', '3', '6', '9', '2', '5', '9', '8' };
        // fw2.write(c);
        // fw2.write(c,2,1);//将字符数组c输入到demo文件中，
        // fw2.write("woxihuan",4,2);//从下标4开始,总共写入2个字符
        fw2.write(98);// 写入单个字符，参数是ASCII码表的int类型
        fw2.flush();
        CloseStreamUtil.closeWriter(fw2);
        System.out.println(fw2.toString());// 对象所属的类的全称（包括包名）@内存地址
    }

    public static void test7() {
        /*
         * 常用的2个read重载， fr.read()读取单个字符, 返回值类型为读到的字符的ASCII码 fr.read(字符数组)
         * 将读取的内容存放到字符数组中。每次读到的字符从下标0开始覆盖
         */

        /*
         * 1.读单个字符的read() FileReader fr = new FileReader("d:\\io\\demo.txt");
         * sop(fr.read());读取单个字符，如果没有字符继续读的话，返回-1 此方式用来读取一个文件： int num =0;
         * while((num = fr.read())!=-1) { sop1((char)num); } fr.close();
         */

        /*
         * 通常情况下字符数组作为缓冲区，一般定义为1024的整数倍 1024个java字符=2k char c[] = new
         * char[1024]; FileReader fr = new FileReader("d:\\io\\demo.txt"); int
         * num = 0; while( ( num = fr.read(c))!=-1) { sop1(new String(c,0,num));
         * } fr.close();
         */
    }

    public static void test8() throws IOException {
        // 创建目的地：
        FileWriter fw = new FileWriter("d:\\demo.txt");
        // 在与已有文件关联：
        FileReader fr = new FileReader("f:\\3G上网卡.txt");
        int ch = 0;
        while ((ch = fr.read()) != -1) {
            fw.write(ch);
        }
        CloseStreamUtil.closeWriter(fw);
        CloseStreamUtil.closeReader(fr);
        // 总结：这个方法不合适，因为一次只能读取写入一个字符，效率太低。
        // 并且这个方法只能复制简单的文本文件。对于其他类型的文件就不能复制了。
    }

    public static void test9() throws IOException {
        // 复制文件的第二种写法：
        FileWriter fw = null;
        FileReader fr = null;
        try {
            fw = new FileWriter("d:\\demdo.rar");
            fr = new FileReader("e:\\张筱雨.rar");
            char[] c = new char[1024];
            int len = 0;
            while ((len = fr.read(c)) != -1) {
                fw.write(c, 0, len);
            }
        } catch (Exception e) {
            // 读写都失败了，必须抛一个异常
            throw new RuntimeException("读写失败");
        } finally {
            CloseStreamUtil.closeWriter(fw);
            CloseStreamUtil.closeReader(fr);
        }
    }

    private static void test10() throws Exception {
        /*
         * 字符流的写缓冲区技术 对应类: BufferedWriter BufferedReader 缓冲区要结合流才能使用
         * 在流的技术上对流功能进行的增强 缓冲区是为了提高流的操作效率而出现的技术 所以在使用缓冲区之前必须现有流对象
         * 缓冲区当中提供了一个跨平台的换行符
         */
        // 创建目的文件流
        FileWriter fw = new FileWriter("d:\\demo.txt");
        // 创建缓冲区。为了提高写入流效率
        BufferedWriter bufw = new BufferedWriter(fw);
        // 将需要提高效率的流对象传入缓冲区参数中
        bufw.write("dfnineo");
        bufw.newLine();// 跨平台的方法，换行
        bufw.write("xxxx");
        // 记住：只要用到了缓冲区就必须要刷新
        bufw.flush();
        CloseStreamUtil.closeWriter(bufw);
        // 其实关闭缓冲区bufw 就是关闭 fw对象，所以就不必关闭fw了
    }

    private static void test11() throws Exception {
        /*
         * 字符流的读缓冲区 该缓冲区提供了一个一次读一行的方法，readLine方便了阅读 循环判断条件line = null;
         */
        // 创建一个读取流对象和文件相关联
        FileReader fr = new FileReader("d:\\demo.txt");
        // 加入缓冲技术，将字符流读取对象作为参数给构造函数
        BufferedReader bufr = new BufferedReader(fr);
        String line = null;
        while ((line = bufr.readLine()) != null) {
            System.out.println(line);
            // 记住readLine方法不会自动回车换行，需要调用println
        }
        CloseStreamUtil.closeReader(bufr);
    }

    // 通过缓冲区复制一个文本文件
    private static void test12() {
        BufferedWriter bufw = null;
        BufferedReader bufr = null;
        try {
            bufw = new BufferedWriter(new FileWriter("d:\\ttt.txt"));
            bufr = new BufferedReader(new FileReader("d:\\sss.txt"));
            String line = null;
            while ((line = bufr.readLine()) != null) {
                bufw.write(line);
                bufw.newLine();
                bufw.flush();
            }
        } catch (Exception e) {
            throw new RuntimeException("读写失败");
        } finally {
            CloseStreamUtil.closeWriter(bufw);
            CloseStreamUtil.closeReader(bufr);
        }
    }
}

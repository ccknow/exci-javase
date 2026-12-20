package cn.test006.t_io.test002;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Map;
import java.util.Properties;
import java.util.Scanner;
import java.util.Set;
import java.util.zip.GZIPOutputStream;
import cn.utils.CloseStreamUtil;

public class Test001 {
    public static void main(String[] args) throws Exception {
        // time();
        test51();
        // test3();
        // test4();
        // method21();
        // method21_1();
        // method21_2();
        // method21_3();
        // method23();
        // method25_3();
    }

    // gzip测试
    public static void t001() throws Exception{
        String data = "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa";
        byte[] b = data.getBytes();
        System.out.println("原始数据的大小：" + b.length);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        GZIPOutputStream gout = new GZIPOutputStream(out);
        b = out.toByteArray();
        System.out.println("aaa：" + b.length);
        gout.write(b);
        CloseStreamUtil.closeOutputStream(gout);
        b = out.toByteArray();
        System.out.println("bbb：" + b.length);
        FileOutputStream fos = new FileOutputStream("out/ok.txt");
        fos.write(b);
        fos.flush();
        CloseStreamUtil.closeOutputStream(fos);
    }

    public static void time() {
        // 计算程序运行时间
        long start = System.currentTimeMillis();
        test2();
        long end = new Date().getTime();
        System.out.println(start + "      " + end + "    " + (end - start));
    }

    // FileWriter可以写一个字符（int形式参数）、字符数组、字符串
    public static void test1() throws Exception {
        // 创建一个FileWriter对象，该对象一被初始化就必须要明确被操作的文件
        // 该文件会被创建到指定名录下。如果该目录下已有同名文件将被覆盖
        // 其实该步就是明确数据要存放的目的地
        FileWriter fw = new FileWriter("z_test006_files/temp0/demo.txt");
        // 调用了write方法，将字符串写到了流里面去了
        fw.write("abcde");//
        fw.flush();// 将缓冲区里面的数据刷新到了目的地中
        fw.write("haha");
        // fw.flush();
        CloseStreamUtil.closeWriter(fw);
        // 关闭流资源，但关闭之前会刷新一次数据。
        // 和flush的区别：flush刷新后，流可以继续使用，close刷新后，会将流关闭
    }

    public static void test2() {
        // 在默认文件夹内创建一个文件
        FileWriter fw = null;
        try {
            // 每次执行此方法都会创建（覆盖）dem4.txt
            fw = new FileWriter("z_test006_files/temp0/demo4.txt");
            fw.write("dddemp4");
            System.out.println(fw.getEncoding());
        } catch (IOException e) {
            System.out.println(e.toString());
        } finally {
            CloseStreamUtil.closeWriter(fw);
        }
    }

    public static void test3() {
        FileWriter fw = null;
        try {
            // 传递一个true参数，不覆盖已有文件，并在文件末尾处进行数据续写
            fw = new FileWriter("z_test006_files/temp0/demo3.txt", true);
            fw.write("eee\r\nff");// windows系统用 \r\n 来标识换行
        } catch (IOException e) {
            System.out.println("sssss" + e.toString());
        } finally {
            CloseStreamUtil.closeWriter(fw);
        }
    }

    public static void test4() {
        // 创建一个文件读取流对象，和指定名称的文件相关联
        // 要保证该文件存在，如果不存在，那么发生异常FileNotFoundException
        // Reader可以读取一个字符，字符数组
        FileReader fr = null;
        try {
            // 一次读一个字符
            fr = new FileReader("z_test006_files/temp/西游漫注.txt");
            /*
             * 读取的是字符的int标识 0-65535 int ch = fr.read();//调用读取流的read方法
             * read():一次读取一个字符，并且会自动往下读，如果没有独到字符，即文件已经没有字符，则返回-1
             */
            int ch = -1;
            // 得到文本编码方式fr.getEnconding()
            System.out.println(fr.getEncoding());
            // 一次读一个字符
            while ((ch = fr.read()) != -1) {
                System.out.print((char) ch);
            }
        } catch (Exception e) {
            System.out.println("ssss" + e.toString());
        } finally {
            CloseStreamUtil.closeReader(fr);
        }
    }

    public static void test5() {
        // 创建一个字符缓冲区（字符数组）一次读取多个字符
        FileReader fr = null;
        try {
            fr = new FileReader("z_test006_files/temp/西游漫注.txt");
            // 定义一个字符数组，用于存储独到的字符
            // 这个read(char[])返回的是独到字符的个数
            char[] buf = new char[1024];
            // 一个字符占用两个字节，1024个字符是2048个字节，1024个字节是1K，2048个字节是2K
            // char[]的大小一般定义为1024
            int leng = 0;
            while ((leng = fr.read(buf)) != -1) {
                System.out.print(new String(buf, 0, leng));
            }
            /*
             * fr一次读取N个字符，N就是字符数组的长度。 int num = fr.read(buf); for(int num= 0;num!=-1;) {
             * 
             * System.out.print(new String (buf,0,num)); num = fr.read(buf); }
             */
        } catch (IOException e) {
            System.out.println("sssss" + e.toString());
        } finally {
            CloseStreamUtil.closeReader(fr);
        }
    }

    public static void test6() {
        // 需求：读取一个.java文件，并打印在控制台上
        // 既然要读取一个文本文件，那么应该使用字符流Reader()
        FileReader fr = null;
        char[] buf = new char[1024];
        int len = 0;
        try {
            fr = new FileReader("z_test006_files/temp/西游漫注.txt");
            while ((len = fr.read(buf)) != -1) {
                System.out.print(new String(buf, 0, len));
            }
        } catch (Exception e) {
            System.out.println("ttttt" + e.toString());
        } finally {
            CloseStreamUtil.closeReader(fr);
        }
    }

    // 复制文件
    public static void test7() {
        // 创建目的地
        FileWriter fw = null;
        FileReader fr = null;
        try {
            // 输出文件如果不存在，会自动创建；输入文件必须存在
            fw = new FileWriter("z_test006_files/temp0/okok.txt", true);
            // 与已有文件关联
            fr = new FileReader("z_test006_files/temp0/demo.txt");
            char[] buf = new char[1024];
            int len = 0;
            while ((len = fr.read(buf)) != -1) {
                fw.write(buf, 0, len);
                fw.flush();
            }
        } catch (Exception e) {
            System.out.println("文件没有找到" + e.toString());
        } finally {
            CloseStreamUtil.closeReader(fr);
            CloseStreamUtil.closeWriter(fw);
        }
    }

    public static void test8() {
        FileWriter fw = null;
        FileReader fr = null;
        try {
            fw = new FileWriter("z_test006_files/temp0/okok.txt");
            fr = new FileReader("z_test006_files/temp0/demo.txt");
            char[] ch = new char[1024];
            for (int num = fr.read(ch); num != -1;) {
                System.out.print(new String(ch, 0, num));
                fw.write(ch);
                num = fr.read(ch);
            }
        } catch (IOException e) {
            System.out.println("ssss" + e.toString());
        } finally {
            CloseStreamUtil.closeReader(fr);
            CloseStreamUtil.closeWriter(fw);
        }
    }

    // 需求：检查一个txt文档中的字符个数
    public static void test9() {
        FileReader fr = null;
        int i = 0;
        try {
            fr = new FileReader("z_test006_files/temp0/demo3.txt");
            int ch = 0;
            while ((ch = fr.read()) != -1) {
                i++;
            }
            // 包含回车换行等特殊字符
            System.out.println("这个txt文件的个数是：" + i);
        } catch (Exception e) {
            System.out.println("ss" + e.toString());
        } finally {
            CloseStreamUtil.closeReader(fr);
        }
    }

    public static void test10() throws Exception {
        // 创建一个字符写入流对象
        FileWriter fw = new FileWriter("z_test006_files/temp0/buf.txt");
        // 为了提高字符写入流的效率，加入了缓冲技术,只要将被提高效率的流对象，作为参数传递给缓冲区的构造函数即可
        // 缓冲区的原理是对象中封装了数组
        BufferedWriter bufw = new BufferedWriter(fw);
        // 缓冲区也是Writer的子类,也可以用5种write()方法
        bufw.write("abcdef");
        // 记住：只要用到缓冲区，就要记得刷新
        for (int i = 0; i < 9; i++) {
            bufw.write("higklmn  " + i);
            bufw.newLine();
            bufw.flush();
        }
        CloseStreamUtil.closeWriter(bufw);
        /*
         * 其实关闭缓冲区，就是在关闭 new FileWriter("buf.txt")对象.
         * 所以，在bufw.close后，就没有必要关闭fw.close()了; fw.close();
         */
        /*
         * BufferedWriter 提供了一个新方法：newLine()分隔符，可以跨平台的 bufw.write("abce\r\nsffs");
         * 可以这么写，但是在不同系统中，换行符不一定相同。所以，为了跨平台，就应该用newLine()方法 这方法只在缓冲区里面
         * 注意：只有BufferWiter类里面有newLine()方法，只能用此类对象来调用。其他的类没有
         */
    }

    public static void test11() throws Exception {
        // 在创建缓冲区之前，必须要有流对象
        FileWriter fw = null;
        BufferedWriter bfw = null;
        try {
            fw = new FileWriter("z_test006_files/temp0/demo11.txt");
            // 创建BufferWritered对象
            bfw = new BufferedWriter(fw);
            for (int i = 0; i < 10; i++) {
                bfw.write("woaini  " + i);
                bfw.newLine();
                bfw.flush();
            }
        } catch (Exception e) {
            throw new RuntimeException("文件操作失败");
        } finally {
            CloseStreamUtil.closeWriter(bfw);
        }
    }

    // 演示字符缓冲区BufferedReader
    public static void test12() throws Exception {
        /*
         * 演示字符缓冲区BufferedReader 特有方法：readLine() 每次读入一行，但是不读取换行结束符 readLine()方法原理：
         * 无论读一行，还是读取多个字符，最终都是在硬盘上一个个的读。最终都会 调用read()一次读一个字符的方法
         */
        // 第一步：创建字符输入流对象：
        FileReader fr = new FileReader("z_test006_files/temp/西游漫注.txt");
        // 第二步:创建字符输入流缓冲区对象
        BufferedReader bur = new BufferedReader(fr);
        // 第三步：使用BufferedReader的特有方法，一次读一行
        /*
         * 读取一行： String line = bur.readLine(); 当读到末尾的时候返回值为null
         * System.out.println(line); bur.close();
         */
        // 读取多行：
        String line = null;
        while ((line = bur.readLine()) != null) {
            System.out.println(line);
        }
        CloseStreamUtil.closeReader(bur);
    }

    public static void test13() {
        /*
         * 通过缓冲区复制一个文本文件 readLine()实质还是read()读单个数据的方式，将数据读到缓冲区中，遇到\r\n不读，然后将缓冲区的数据一次输出。
         * BufferedReader提供了String readLine()方法，一次读一行，方便对文本数据获取
         * 当readLine()返回值是null时，就是读到了末尾 注意：readLine()并不读回车换行符
         */
        BufferedReader bufr = null;
        BufferedWriter buwr = null;

        try {
            // 将ttt.txt的内容复制到ddd文件中
            bufr = new BufferedReader(new FileReader("z_test006_files/temp/西游漫注.txt"));
            buwr = new BufferedWriter(new FileWriter("z_test006_files/temp0/demo13.txt"));
            String line = null;
            while ((line = bufr.readLine()) != null) {
                buwr.write(line);
                buwr.flush();
                buwr.newLine();// 如果不加这一句就是去除所有回车
            }
        } catch (Exception e) {
            throw new RuntimeException("读写失败");
        } finally {
            CloseStreamUtil.closeReader(bufr);
            CloseStreamUtil.closeWriter(buwr);
        }
    }

    // 演示LineNumberReader
    public static void test14() throws Exception {
        LineNumberReader lnr = null;
        try {
            FileReader fr = new FileReader("z_test006_files/temp/西游漫注.txt");
            lnr = new LineNumberReader(fr);
            String line = null;
            // 设置起始点number，行号为number+1开始
            lnr.setLineNumber(0);
            while ((line = lnr.readLine()) != null) {
                // 输出行号，从1开始
                System.out.println(lnr.getLineNumber() + ":" + line);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            CloseStreamUtil.closeReader(lnr);
        }
    }

    /*
     * 字节流： InputStream 读 OutputStream 写
     * 
     * FileReader FileWriter使用的是默认码表 字符流使用的是字符数组，字节流使用的是字节数组 有三个write()方法 void
     * write(byte[] b) void write(byte[] b, int off, int len) void write(int b)
     * b是字节对应的ASII码
     */

    // 演示字节流1
    public static void test15() throws Exception {
        FileOutputStream fos = new FileOutputStream("z_test006_files/temp0/demo.txt");
        // 字符串变成字节数组：getBytes();
        // 字符串变成字符数组：toCharArray();
        fos.write("ssss".getBytes());
        // 字节流不需要刷新，但是需要关闭资源
        // 写中文无乱码
        CloseStreamUtil.closeOutputStream(fos);
    }

    // 演示字节流2
    public static void test16() throws IOException {
        FileInputStream fis = new FileInputStream("z_test006_files/temp0/buf.txt");
        int ch = 0;
        while ((ch = fis.read()) != -1) {
            System.out.print((char) ch);
            // 读中文有乱码
        }
        CloseStreamUtil.closeInputStream(fis);
    }

    // 演示字节流3
    public static void test17() throws Exception {
        FileInputStream fis = new FileInputStream("z_test006_files/temp0/buf.txt");
        byte[] buf = new byte[1024];
        int len = 0;
        while ((len = fis.read(buf)) != -1) {
            System.out.print(new String(buf, 0, len));
            // 读中文有乱码，不要用字节流打印、输出文本内容
        }
        CloseStreamUtil.closeInputStream(fis);
    }

    // 演示字节流4
    public static void test18() throws IOException {
        /*
         * 用available()方法定义一个恰好为文件大小的缓冲区 不用循环 这个方法只能适用于小文件的操作，如果大文件就不能用这个方法。会导致内存溢出
         * 还是得以method3()为主
         */
        FileInputStream fis = new FileInputStream("z_test006_files/temp0/buf.txt");
        byte[] buf = new byte[fis.available()];
        fis.read(buf);
        System.out.println(new String(buf));
        CloseStreamUtil.closeInputStream(fis);
    }

    public static void test19() throws Exception {
        // 复制一个图片
        // 缓冲区原理：把硬盘数据读到缓冲区中，从缓冲区中读取文件。不是从硬盘读取文件
        FileInputStream fis = new FileInputStream("z_test006_files/temp/aa.gif");
        FileOutputStream fos = new FileOutputStream("z_test006_files/temp/bb.gif");
        byte[] b = new byte[1024];
        int len = 0;
        while ((len = fis.read(b)) != -1) {
            fos.write(b, 0, len);
        }
        CloseStreamUtil.closeOutputStream(fos);
        CloseStreamUtil.closeInputStream(fis);
        // 注意，虽然字符流也可以复制图片，但是图片复制后无法显示
    }

    public static void test20() throws Exception {
        // 复制一个MP3文件
        FileInputStream fis = new FileInputStream("z_test006_files/temp/T1.agg");
        FileOutputStream fos = new FileOutputStream("z_test006_files/temp/T2.agg");
        byte[] b = new byte[4096];
        int len = 0;
        while ((len = fis.read(b)) != -1) {
            fos.write(b, 0, len);
        }
        CloseStreamUtil.closeOutputStream(fos);
        CloseStreamUtil.closeInputStream(fis);
    }

    public static void test22222() throws IOException {
        FileInputStream fis = new FileInputStream("z_test006_files/temp/T1.ogg");
        FileOutputStream fos = new FileOutputStream("d:/TTTTTT.ogg");
        byte[] temps = new byte[10240];// 10KB
        int i = -1;
        while ((i = fis.read(temps)) != -1) {
            fos.write(temps, 0, i);
        }
        CloseStreamUtil.closeOutputStream(fos);
        CloseStreamUtil.closeInputStream(fis);
    }

    public static void test21() throws Exception {
        long start = System.currentTimeMillis();
        BufferedInputStream buis = new BufferedInputStream(new FileInputStream("d:/winscpchs.zip"));
        BufferedOutputStream buos = new BufferedOutputStream(new FileOutputStream("e:/winscpchs.zip"));
        int i = 0;
        // 因为缓冲区中已经封装了数组，所以不用再定义数组
        // 数据都在内存的缓冲区中操作
        while ((i = buis.read()) != -1) {
            // System.out.println(i);
            buos.write(i);
            buos.flush();
        }
        CloseStreamUtil.closeOutputStream(buos);
        CloseStreamUtil.closeInputStream(buis);
        long end = System.currentTimeMillis();
        System.out.println(end - start + "毫秒");
    }

    public static void test21_1() throws IOException {
        long start = System.currentTimeMillis();
        FileInputStream fis = new FileInputStream("d:/winscpchs.zip");
        FileOutputStream fos = new FileOutputStream("e:/winscpchs.zip");
        int i = -1;
        byte[] bytes = new byte[1024];
        while ((i = fis.read(bytes)) != -1) {
            fos.write(bytes, 0, i);
        }
        CloseStreamUtil.closeOutputStream(fos);
        CloseStreamUtil.closeInputStream(fis);
        long end = System.currentTimeMillis();
        System.out.println(end - start + "毫秒");
    }

    public static void test21_2() throws IOException {
        long start = System.currentTimeMillis();
        BufferedInputStream buis = new BufferedInputStream(new FileInputStream("d:/winscpchs.zip"));
        BufferedOutputStream buos = new BufferedOutputStream(new FileOutputStream("e:/winscpchs.zip"));
        int i = 0;
        byte[] bytes = new byte[1024];
        // 因为缓冲区中已经封装了数组，所以不用再定义数组
        // 数据都在内存的缓冲区中操作
        while ((i = buis.read(bytes)) != -1) {
            // System.out.println(i);
            buos.write(bytes, 0, i);
        }
        CloseStreamUtil.closeOutputStream(buos);
        CloseStreamUtil.closeInputStream(buis);
        long end = System.currentTimeMillis();
        System.out.println(end - start + "毫秒");
    }

    public static void test21_3() throws IOException {
        long start = System.currentTimeMillis();
        BufferedInputStream buis = new BufferedInputStream(new FileInputStream("d:/winscpchs.zip"));
        BufferedOutputStream buos = new BufferedOutputStream(new FileOutputStream("e:/winscpchs.zip"));
        int i = 0;
        byte[] bytes = new byte[1024];
        // 因为缓冲区中已经封装了数组，所以不用再定义数组
        // 数据都在内存的缓冲区中操作
        while ((i = buis.read(bytes)) != -1) {
            // System.out.println(i);
            buos.write(bytes, 0, i);
        }
        CloseStreamUtil.closeOutputStream(buos);
        CloseStreamUtil.closeInputStream(buis);
        long end = System.currentTimeMillis();
        System.out.println(end - start + "毫秒");
    }
    /*
     * 读取键盘录入 System.out：对应的是标准输出设备，控制台 System.in：对应的是标准输入设备：键盘
     */

    public static void test22() throws IOException {
        // 如果只输出一个字符，回车的时候默认将/r /n打印
        InputStream in = System.in;
        int i = in.read();
        int i1 = in.read();
        int i2 = in.read();
        System.out.println(i);
        System.out.println(i1);
        System.out.println(i2);
    }

    public static void test23() throws IOException {
        InputStream in = System.in;
        int ch;
        while ((ch = in.read()) != -1) {
            System.out.println(ch);
        }
    }

    public static void test24() throws IOException {
        InputStream in = System.in;
        StringBuilder sb = new StringBuilder();
        while (true) {
            int ch = in.read();
            if (ch == '\r') {
                continue;
            }
            if (ch == '\n') {
                // 将字符转换为字符串
                String s = sb.toString();
                // 如果输入over，程序停止
                if ("over".equals(s)) {
                    break;
                }
                System.out.println(s.toUpperCase());
                // 清空缓冲区
                sb.delete(0, sb.length());
            } else {
                sb.append((char) ch);
            }
        }
    }

    public static void test25() throws IOException {
        InputStream in = System.in;
        StringBuilder sb = new StringBuilder();
        while (true) {
            int ch = in.read();
            if (ch == '\r') {
                continue;
            }
            if (ch == '\n') {
                // 将字符转换为字符串
                String s = sb.toString();
                // 如果输入over，程序停止
                if ("over".equals(s)) {
                    break;
                }
                System.out.println(s.toUpperCase());
                // 清空缓冲区
                sb.delete(0, sb.length());
            } else {
                sb.append((char) ch);
            }
        }
    }

    // 演示Scanner类
    public static void test251() throws IOException {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入字符串：");
        while (true) {
            String line = scanner.next();
            System.out.println(Arrays.toString(line.getBytes()));

            if ("exit".equals(line)) {
                break;
            }
            System.out.println("---" + new String(line.getBytes(), "utf-8"));
        }
    }

    public static void test252() throws IOException {
        // Scanner默认使用空格作为分割符来分隔文本，但允许你指定新的分隔符
        // Scanner s = new Scanner("aaa bbb ccc ddd,eee ffff ggg");
        // s.useDelimiter(" |,");//使用空格或者逗号作为分隔符
        Scanner s = new Scanner("123 asdf sd 45 789 sdf asdfl,sdf.sdfl,asdf    ......asdfkl    las");
        s.useDelimiter(" |,|\\.");
        while (s.hasNext()) {
            System.out.println(s.next());
        }
    }

    public static void test253() throws IOException {
        Scanner scanner = new Scanner(new File("d:/cpic/rowkeylist.txt"));
        String s = "你好";
        // getBytes采取何种默认的编码方式是根据此文件的编码方式选择的。如果此文件是UTF-8那么默认的编码方式即UTF-8
        // 此文件（Test001.java）是utf-8编码的，所以String.getBytes默认采用的UTF-8编码
        byte[] bytes = s.getBytes();// [-28, -67, -96, -27, -91, -67]
        byte[] bytes1 = s.getBytes("GBK");// [-60, -29, -70, -61]
        byte[] bytes2 = s.getBytes("UTF-8");// [-28, -67, -96, -27, -91, -67]
        System.out.println(Arrays.toString(bytes));
        System.out.println(Arrays.toString(bytes1));
        System.out.println(Arrays.toString(bytes2));

        System.out.println(new String(bytes));
        System.out.println(new String(bytes1, "gbk"));
        System.out.println(new String(bytes2));
        System.out.println();
        System.out.println();
        while (scanner.hasNextLine()) {
            scanner.nextLine();
            System.out.println(scanner.nextLine());
        }
    }

    // 将字节流转换成字符流，利用字符流中的方法
    public static void test26() throws IOException {
        /*
         * readLine()是BufferedReader的方法 键盘录入的read()是字节流InpuStream的方法
         * 将字节流转换为字符流，然后使用字符流缓冲区的ReadLine()的方法
         */
        // 获取InputStream对象：键盘录入
        InputStream in = System.in;
        // 将字节流对象转换为字符流对象 字节流转字符流的桥梁
        InputStreamReader isr = new InputStreamReader(in);
        // 为提高效率，使用字符流缓冲区技术
        BufferedReader br = new BufferedReader(isr);
        String line = null;
        while ((line = br.readLine()) != null) {
            // 定义over为结束标记
            if ("over".equals(line)) {
                break;
            }
            // 将字符转换为大写输出
            System.out.println(line.toUpperCase());
        }
        CloseStreamUtil.closeReader(br);
    }

    public static void test27() throws IOException {
        /*
         * OutputStream out = System.out; 字节流转换为字符流的桥梁 OutputStreamWriter osw = new
         * OutputStreamWriter(out); BufferedWriter buw = new BufferedWriter(osw);
         */
        BufferedWriter buw = new BufferedWriter(new OutputStreamWriter(System.out));
        /*
         * 键盘录入： InputStream in = System.in; 将字符流对象转换为字节流对象 InputStreamReader isr = new
         * InputStreamReader(in); 将字节流转换为字符流 BufferedReader bur = new
         * BufferedReader(isr);
         */
        BufferedReader bur = new BufferedReader(new InputStreamReader(System.in));

        String line = null;
        while ((line = bur.readLine()) != null) {
            // 定义over为结束标记
            if ("over".equals(line))
                break;
            // 将字符转换为大写输出
            buw.write(line.toUpperCase());
            buw.newLine();
            buw.flush();
        }
        CloseStreamUtil.closeReader(bur);
        CloseStreamUtil.closeWriter(buw);
    }

    public static void test28() throws IOException {
        /*
         * IO流操作规律：通过三个明确完成
         * 
         * 1、明确源和目的： 源：输入流。 InputStream Reader 目的：输出流。 OutputStream Writer 2、操作的是不是纯文本
         * 是：字符流 不是：字节流 3、明确设备 源头：键盘、硬盘、内存 目的：内存、硬盘、控制台
         * 
         * 转换流对象是为了配合字符码表而生的，码表只有转换流可以使用
         */
        // 改变标准输入输出设备
        System.setIn(new FileInputStream("h://ok.txt"));
        System.setOut(new PrintStream("h://qq.txt"));
    }

    public static void test29() throws IOException {
        // 改变输入设备
        System.setIn(new FileInputStream("h://if.java"));
        // 改变输出设备
        System.setOut(new PrintStream("H://zz.txt"));

        // 键盘输入
        BufferedReader bur = new BufferedReader(new InputStreamReader(System.in));
        // 控制台输出
        BufferedWriter buw = new BufferedWriter(new OutputStreamWriter(System.out));
        String line = null;
        while ((line = bur.readLine()) != null) {
            if ("over".equals(line))
                break;
            buw.write(line.toUpperCase());
            buw.newLine();
            buw.flush();
        }
        CloseStreamUtil.closeReader(bur);
        CloseStreamUtil.closeWriter(buw);
    }

    public static void test30() {
        // 保存异常日志信息
        try {
            int[] arr = new int[2];
            System.out.println(arr[2]);
        } catch (Exception e) {
            try {
                PrintStream ps = new PrintStream("h:/zz.log");
                Date d = new Date();
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                String s = sdf.format(d);
                ps.println(s);
                // ps.println(d.toString());
                System.setOut(ps);
            } catch (IOException ee) {
                throw new RuntimeException("日志文件创建失败");
            }
            e.printStackTrace(System.out);
        }
        // 日志包log4j,有很多关于日志文件创建的对象
    }

    // 保存系统信息
    public static void test31() throws Exception {
        Properties prop = System.getProperties();
        PrintStream ps = new PrintStream("z_test006_files/temp/test31.txt");
        prop.list(ps);
        CloseStreamUtil.closeOutputStream(ps);
    }

    // 注意：以下两个方法中只创建了文件封装的对象，并没有创建文件。
    // 所以没有调用系统底层资源，没有异常发生
    public static void test32() {
        // 在h盘下面创建一个abc文件夹，然后再创建一个a.txt文件
        File f1 = new File("z_test006_files/temp/a.txt");
        // f1和f2的功能是一致的
        File f2 = new File("z_test006_files/temp/", "b.txt");

        // 先在h盘下创建一个文件夹abc
        File d = new File("h://abc");
        // 创建文件t.txt
        File f3 = new File(d, "c.txt");
        System.out.println(f1);
        System.out.println(f2);
        System.out.println(d);
        System.out.println(f3);
    }

    public static void test33() {
        // 跨平台分隔符：File.separator
        File f1 = new File("h:" + File.separator + "abc" + File.separator + "a.txt");
        System.out.println(f1);
    }

    public static void test34() throws IOException {
        File f = new File("h:" + File.separator + "oo.txt");
        // 创建：在指定位置创建文件，如果文件存在则不创建，返回false
        // 和输出流不一样，输出流如果文件存在，则覆盖
        /*
         * 创建临时文件： File.createTempFile(String 文件名,String 扩展名);
         * File.createTempFile(String 文件名,String 扩展名,File 目录);
         */
        System.out.println(f.createNewFile());
        System.out.println(f.delete());
        // 删除
        // boolean f.delete()删除失败返回假
        // void f.deleteOnExit()程序运行结束后删除临时文件
    }

    public static void test35() throws IOException {
        // 判断：
        /*
         * 注意，如果 File f = new File("h:"+File.separator+"abc"+File.separator+"oo.txt");
         * abc路径如果不存在的话，则会抛出异常，创建失败
         */
        File f = new File("h:" + File.separator + "oo.txt");
        System.out.println(f.createNewFile());// 能创建？
        System.out.println(f.canExecute());// 能执行？
        System.out.println(f.canRead());// 能读？
        System.out.println(f.canWrite());// 能写？
        System.out.println(f.exists());// 文件是否存在？
        // 只要文件存在的情况下才能用流去读文件
    }

    public static void test36() {
        // 创建文件夹
        File dir = new File("h:" + File.separator + "abc");
        boolean b1 = dir.mkdir();// 创建h盘下的目录abc
        System.out.println(b1);// 查看有没有成功创建目录
        // boolean mkdir()只能创建一级目录
        // boolean mkdirs()可以创建多级目录
        File dir1 = new File("h:" + File.separator + "abcd" + File.separator + "abcd" + File.separator + "abcd");
        boolean b2 = dir1.mkdirs();
        System.out.println(b2);
    }

    public static void method37() {
        File f = new File("h:" + File.separator + "a.txt");
        // 注意：此时a.txt尚未创建，f仅仅是包装的一个对象
        // 所以下列两个判断结果都是false
        System.out.println(f.isDirectory());// 是否是目录：false
        System.out.println(f.isFile());// 是否是文件：false
        System.out.println(f.exists());// 文件是否存在？

        /*
         * h://a.txt既可以是文件，也可以是文件夹。所以，要用f.exists()来判断 f.createNewFile(); f.mkdir();
         * 
         * isHidden()是否是隐藏文件 isAbsolute()判断文件路径是否是绝对路径，即使文件不存在也能判断
         */
    }

    public static void method38() throws IOException {
        /*
         * 获取信息 String getName()获取名称 String getPath()获取路径 String getParent()获取父路径 String
         * getAbsolutePath()获取绝对路径 "File对象toString()就变成了字符串" "字符串new一下就变成了File对象" long
         * lastModified()最后一次修改的时间 long length()文件的字节数
         */
        File f1 = new File("h:" + File.separator + "abc" + File.separator + "oo.txt");
        File f2 = new File(File.separator + "abc" + File.separator + "oo.txt");
        System.out.println(f1.mkdirs());
        // 当文件创建的是绝对路径的时候，getPath 和getAbsolutePath()是一样的
        System.out.println(f1.getPath());
        System.out.println(f1.getAbsolutePath());
        // 相对路径的时候，getPath 是相对路径 ；getAbsolutePath()是绝对路径
        System.out.println(f2.getPath());
        System.out.println(f2.getAbsolutePath());
        // 当File对象是绝对路径的时候getParent是其父目录
        // 当File对象是相对路径的时候getParent是相对路径，如果没有指定相对路径名，则为null
        System.out.println(f1.getParent());
        System.out.println(f2.getParent());
    }

    public static void method39() {
        File f1 = new File("h:\\IF.java");
        File f2 = new File("c:\\IF.txt");
        /*
         * boolean renameTo()方法 要保证没有同名文件 如果在同一个路径下，将f1的名字变为f2的名字。内容不变
         * 如果不在统一路径，f1被删除，f2被创建。内容不变 不会抛出异常
         */
        System.out.println(f1.renameTo(f2));
        System.out.println(f1.renameTo(f2));
    }

    public static void test40() {
        // 列出系统盘符
        File[] files = File.listRoots();
        for (File f : files) {
            System.out.println(f);
        }
    }

    public static void test41() {
        /*
         * 列出指定盘符下的所有文件和文件夹，包含隐藏文件 注意：File()中参数必须为文件夹才可以，
         * 如果参数为一个文件的话，f.list()返回值为null，那么无法遍历。
         */
        File f = new File("d:/PWDorcl.ora");
        String[] names = f.list();
        if (names != null && names.length > 0) {
            for (String name : names) {
                System.out.println(name);
            }
        }
    }

    public static void test42() {
        // 文件名过滤，找到h:\tt文件夹下面扩展名为.java文件
        File f = new File("h:\\tt");
        // f.list返回的是一个字符串数组，里面包含所有h:\tt的名称
        String[] files = f.list(new FilenameFilter() {
            // FilenameFilter文件名称过滤器，实现accept方法
            // 方法中匹配要取出的文件
            public boolean accept(File f, String name) {
                return name.endsWith(".java");
            }
        });

        // .java文件的个数
        System.out.println("len:" + files.length);
        for (String ff : files) {
            System.out.println(ff);
        }
    }

    public static void test43() {
        // 取出当前目录下的所有文件，包含隐藏文件
        // 注意：只能取当前目录下的文件，不能取子目录
        File f = new File("h:\\");
        File[] files = f.listFiles();
        for (File ff : files) {
            System.out.println(ff.getName() + "::" + ff.length());
        }
    }

    public static void method44() throws IOException {
        File f = new File("h:" + File.separator + "oo.txt");
        /*
         * 与系统有关的名称分隔符，字符串。 windows下是 \ File.separator
         * 
         * 与系统有关的路径分隔符，字符串。windwos下是 ; File.pathSeparator
         */
        System.out.println(f.separator);
        System.out.println(f.pathSeparator);
        // URI: file:/h:/oo.txt
        System.out.println(f.toURI());
    }

    // 递归
    public static int method45(int i) {
        // 求1到100的和
        if (i == 1)
            return 1;
        else
            return i + method45(i - 1);
    }

    public static int method46(int i) {
        // 求10的阶乘
        if (i == 1)
            return 1;
        else
            return i * method46(i - 1);
    }

    public static int method47(int i) {
        // 求 斐波那契数列 中第10个数的值
        if (i == 1 | i == 2)
            return 1;
        else
            return method47(i - 1) + method47(i - 2);
    }

    public static double method48(double i) {
        // 1/2 + 1/3 + 1/4 +...+1/n + ……求用递归的方法求此f(n)=1/n+f(n-1)
        if (i == 3)
            return 0.5;
        else
            return 1.0 / i + method48(1.0 / i - 1);
    }

    public static void method49() {
        /*
         * 删除文件和目录： 如果文件夹中有文件的话，不能删除，必须将文件夹中的文件全部删除后才可以 所以，在windows中，删除目录是从里往外删的
         */
        File f = new File("h:\\SQLServer2005");
        removeDir(f);
    }

    public static void removeDir(File dir) {
        File[] files = dir.listFiles();
        for (int x = 0; x < files.length; x++) {
            if (files[x].isDirectory()) {
                /*
                 * 不是隐藏文件并且是目录 !files[x].isHidden()&&files[x].isDirectory()
                 */
                removeDir(files[x]);
            } else
                files[x].delete();
        }
        dir.delete();
    }

    /*
     * Properties解析： Properties 是hashtable的子类 具备map集合的特点，而且它里面存储的键值对都是字符串
     * 是集合中和IO技术相结合的集合容器 该对象特点：可以用于键值对形式的配置文件 不仅可以操作键值对，还可以操作硬盘上的数据 可以从流中获取键值对信息
     */
    public static void test50() {
        Properties prop = new Properties();
        // 设置属性
        prop.setProperty("zhangsan", "30");
        prop.setProperty("lisi", "40");
        // 打印属性 {zhangsan=30, lisi=40}
        System.out.println(prop);
        // 获取lisi属性的value
        String value = prop.getProperty("lisi");
        // 打印获取lisi属性的value 40
        System.out.println(value);
        // 获取Properties元素的集合。返回结果是：Set<String>
        Set<String> names = prop.stringPropertyNames();
        // 遍历
        for (String s : names) {
            System.out.println(s + "::" + prop.getProperty(s));
        }
    }

    public static void test51() throws Exception {
        // 将流中的数据存储到集合中
        // 将info.txt中的数据操作
        Properties p = new Properties();
        p.load(new BufferedReader(new FileReader("h:/hh.txt")));

        Set<String> sp = p.stringPropertyNames();
        for (String s : sp) {
            System.out.println(s);
        }

        Set<Map.Entry<Object, Object>> se = p.entrySet();
        for (Map.Entry<Object, Object> me : se) {
            System.out.println(me.getKey() + "---" + me.getValue());
        }
    }

    public static void method52() {
        /*
         * 常用方法 Object setProperty(String key, String value)返回value Object
         * setProperty(String key)返回null String getProperty(Strign
         * key)返回key的value。如果没有，返回null Set<String> stringPropertyNames() 返回结果集合
         */
        Properties prop = new Properties();
        prop.setProperty("zhangsan", "20");
        prop.setProperty("lisi", "30");
        prop.setProperty("ee", "40");
        prop.setProperty("bb", "50");
        prop.setProperty("cc", "60");
        prop.setProperty("dd", "70");
        System.out.println(prop.get("lisi"));
        Set<String> name = prop.stringPropertyNames();
        for (String s : name) {
            System.out.println(s + "::" + prop.getProperty(s));
        }
    }
}

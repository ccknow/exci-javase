package cn.test006.t_io.test006;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.CharArrayReader;
import java.io.CharArrayWriter;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.OutputStream;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Properties;
import java.util.Set;
import java.util.SortedMap;

import cn.utils.CloseStreamUtil;

public class Test001 {
    public static void main(String[] args) throws Exception {
        test5();
    }

    private static void test0() {
        Properties p = System.getProperties();
        p.list(System.out);
    }

    private static void test1() throws Exception {
        String s = "abc";
        byte[] b = s.getBytes();
        ByteArrayInputStream bis = new ByteArrayInputStream(b);
        for (int i = 0; i < b.length; i++) {
            System.out.print(bis.read());
        }
        CloseStreamUtil.closeInputStream(bis);
    }

    // 如果是汉字，则出现乱码
    private static void test2() throws Exception {
        String s = "你好，今天我来啦";
        byte[] b = s.getBytes();
        ByteArrayInputStream bis = new ByteArrayInputStream(b);
        int i;
        while ((i = bis.read(b, 0, 2)) != -1) {
            System.out.print((char) i);
        }
        CloseStreamUtil.closeInputStream(bis);
    }

    // 一次读一个字符数组，读2次，第二次把小写转换为大写
    private static void test3() throws Exception {
        String s = "abcdefg";
        byte[] b = s.getBytes();
        ByteArrayInputStream bis = new ByteArrayInputStream(b);
        for (int i = 0; i < 2; i++) {
            int c;

            while (-1 != (c = bis.read())) {
                if (0 == i) {
                    System.out.print((char) c);
                } else {
                    System.out.print(Character.toUpperCase((char) c));
                }
            }
            System.out.println();
            bis.reset();
            CloseStreamUtil.closeInputStream(bis);
        }
    }

    // ByteArrayOutputStream
    private static void test4() throws Exception {
        String str = "hello world welcome";

        byte[] b = str.getBytes();
        ByteArrayOutputStream f = new ByteArrayOutputStream();

        // 将字节数组写到流中
        f.write(b);
        // 构造一个新的字节数组，这个数组和b一样
        byte[] c = f.toByteArray();
        for (int i = 0; i < c.length; i++) {
            System.out.print((char) c[i]);
        }

        OutputStream os = new FileOutputStream("test.txt");
        f.writeTo(os);
        CloseStreamUtil.closeOutputStream(os);
        CloseStreamUtil.closeOutputStream(f);
    }

    // CharArrayReader,用这个可以一次读一个字符数组
    private static void test5() throws Exception {
        String s = "大家好，我是新来的";
        char[] c = new char[s.length()];
//        s.getChars(0, s.length(), c, 0);
//        for (int i = 0; i < c.length; i++) {
//            System.out.print(c[i]);
//        }

        CharArrayReader car = new CharArrayReader(c);
        int i;
        while ((i = car.read()) != -1) {
            System.out.print((char) i);
        }
        CloseStreamUtil.closeReader(car);
    }

    // 改写test5,将读到的字符写入字符流
    private static void test6() throws Exception {
        String s = "大家好，我是新来的";
        char[] c = s.toCharArray();
        for (int i = 0; i < c.length; i++) {
            System.out.print(c[i]);
        }

        Writer w = new FileWriter("CharArrayWriter.txt");
        CharArrayReader car = new CharArrayReader(c);
        CharArrayWriter caw = new CharArrayWriter();

        int i;
        while ((i = car.read()) != -1) {
            System.out.print((char) i);
            caw.writeTo(w);
            
            w.write(i);
            w.flush();
        }
        CloseStreamUtil.closeReader(car);
        CloseStreamUtil.closeWriter(caw);
        CloseStreamUtil.closeWriter(w);
    }

    // 演示数据流，将数据类型写到二进制文件中
    private static void test7() throws Exception {
        OutputStream os = new FileOutputStream("DataOutputStream.txt");
        DataOutputStream dos = new DataOutputStream(os);
        byte b = 3;
        int i = 4567;
        char ch = 'a';
        float f = 3.3f;
        String s = "fuck you";
        long L = 2345666L;
        boolean boo = true;
        dos.writeByte(b);
        dos.writeInt(i);
        dos.writeChar(ch);
        dos.writeFloat(f);
        dos.writeBytes(s);
        dos.writeLong(L);
        dos.writeBoolean(boo);
        CloseStreamUtil.closeOutputStream(dos);
    }

    // 演示数据流，将数据类型读出，读写基本数据类型
    private static void test8() throws Exception {
        String s = "fuck you";
        FileInputStream fis = new FileInputStream("DataOutputStream.txt");
        DataInputStream dis = new DataInputStream(fis);
        byte b = dis.readByte();
        int i = dis.readInt();
        char ch = dis.readChar();
        float f = dis.readFloat();

        // 跳过字符串占用的字节
        dis.skipBytes(s.getBytes().length);
        long L = dis.readLong();
        boolean boo = dis.readBoolean();
        System.out.println(b);
        System.out.println(i);
        System.out.println(ch);
        System.out.println(f);
        System.out.println(L);
        System.out.println(boo);
        CloseStreamUtil.closeInputStream(dis);
        CloseStreamUtil.closeInputStream(fis);
    }

    // 打印系统支持的字符集
    private static void test9() {
        SortedMap<String, Charset> map = Charset.availableCharsets();

        Set<String> set = map.keySet();

        for (Iterator<String> iter = set.iterator(); iter.hasNext();) {
            System.out.println(iter.next());
        }
    }
}

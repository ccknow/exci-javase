package cn.test006.t_io.test007;

import java.io.Console;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

import cn.utils.CloseStreamUtil;

public class Test001 {
    // 自定义IO流
    public static void main(String[] args) throws Exception {
        test14();
    }

    public static void t1() {
        System.out.println("please imput");
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        System.out.println(str);
        int i = sc.nextInt();
        System.out.println(i);
    }

    public static void t2() {
        System.out.println("please imput");
        Console con = System.console();
        String str = con.readLine();
        System.out.println("print:" + str);
        char[] password = con.readPassword();
        System.out.println("please " + password);
    }

    public static void test14() throws Exception {
        FileReader fr = new FileReader("buf.txt");
        MyBufferedReader myfr = new MyBufferedReader(fr);
        String line = null;
        while ((line = myfr.MyReaderLine()) != null) {
            System.out.println(line);
        }
        myfr.myclose();
    }
}

class MyBufferedReader {
    // test14()
    private FileReader r;

    MyBufferedReader(FileReader r) {
        this.r = r;
    }

    // 可以一次读一行的方法：
    public String MyReaderLine() throws IOException {
        // 定义一个临时容器，原BufferedReader封装的是字符数组
        // 定义一个StringBuilder,可变长度的字符串(复习字符串)
        StringBuffer sb = new StringBuffer();
        int ch = 0;
        while ((ch = r.read()) != -1) {
            if (ch == '\r')
                continue;
            if (ch == '\n')
                return sb.toString();
            else
                sb.append((char) ch);

        }
        if (sb.length() != 0)
            return sb.toString();
        return null;
    }

    // 本着谁调用谁处理的原则，此处只声明异常
    public void myclose(){
        CloseStreamUtil.closeReader(r);
    }
}

package cn.test006.t_io.test007;

import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Writer;

public class Test003LuanMa {
    public static void main(String[] args) throws Exception {
        test1();
    }

    private static void test1() throws Exception {
        InputStream is = new FileInputStream("g:/新建文本文档 (5).txt");
        InputStreamReader isr = new InputStreamReader(is, "UTF-16LE");

        // BufferedReader br = new BufferedReader(isr);
        // OutputStream os = new FileOutputStream("G:/xxx.txt");
        // OutputStreamWriter osw = new OutputStreamWriter(os,"GBK");

        Writer w = new FileWriter("G:/xxx.txt");
        char[] c = new char[1024];
        int i;
        while ((i = isr.read(c)) != -1) {
            w.write(c, 0, i);
            w.flush();
        }
    }
}

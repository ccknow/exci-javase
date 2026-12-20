package cn.test006.t_io.test003;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;

import cn.utils.CloseStreamUtil;

public class Test003 {
    public static void main(String[] args) {
        test002();
    }

    // 过滤流BufferedReader,包装节点流FileReader
    // 用此流一次读一行,将读到的数据打印在控制台上
    private static void test001() {
        Reader r = null;
        BufferedReader br = null;
        try {
            r = new FileReader("西游漫注.txt");
            br = new BufferedReader(r);
            String line = null;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            CloseStreamUtil.closeReader(br);
        }
    }

    // 过滤流BufferedWriter,包装节点流FileWriter
    // 用它来复制文本，做个新例子
    private static void test002() {
        Reader r = null;
        Writer w = null;
        BufferedReader br = null;
        BufferedWriter bw = null;
        try {
            r = new FileReader("西游漫注.txt");
            br = new BufferedReader(r);
            w = new FileWriter("Test003_test2().txt", true);
            bw = new BufferedWriter(w);
            String line = null;
            while ((line = br.readLine()) != null) {
                bw.write(line);
                bw.newLine();
                bw.flush();
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            CloseStreamUtil.closeReader(br);
            CloseStreamUtil.closeWriter(bw);
        }
    }
}

package cn.test006.t_io.test004;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.LineNumberReader;
import java.io.OutputStream;
import java.io.Reader;

import cn.utils.CloseStreamUtil;

public class Test002 {

    // 演示过滤流某些类，过滤流包装节点流，是为了给节点流提供新功能
    public static void main(String[] args) {
        test003();

    }

    // LineNumberReader 可以提供自增序号
    private static void test001() {
        Reader r = null;
        LineNumberReader lnr = null;
        try {
            r = new FileReader("temp/Test004_test001().txt");
            BufferedReader br = new BufferedReader(r);
            lnr = new LineNumberReader(br);
            String line = null;
            while ((line = lnr.readLine()) != null) {
                System.out.println(lnr.getLineNumber() + ":" + line);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            CloseStreamUtil.closeReader(lnr);
        }
    }

    // 用字节流复制非文本文件
    private static void test002() {
        InputStream is = null;
        OutputStream os = null;
        try {
            is = new FileInputStream("temp/图片.jpg");
            os = new FileOutputStream("temp/copy_图片.jpg");
            int i;
            byte[] b = new byte[1024];
            while ((i = is.read(b)) != -1) {
                os.write(b, 0, i);
                os.flush();
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            CloseStreamUtil.closeInputStream(is);
            CloseStreamUtil.closeOutputStream(os);
        }
    }

    // 用带缓冲区的BufferedInputStream来改写test002，核心思想是装饰模式
    // 其实我个人觉得和test002没有任何区别
    private static void test003() {
        InputStream is = null;
        OutputStream os = null;
        try {
            is = new FileInputStream("temp/图片.jpg");
            os = new FileOutputStream("temp/copy_图片2.jpg");
            BufferedInputStream bis = new BufferedInputStream(is);
            BufferedOutputStream bos = new BufferedOutputStream(os);
            int i;
            byte[] b = new byte[1024];
            while ((i = bis.read(b)) != -1) {
                bos.write(b, 0, i);
                bos.flush();
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            CloseStreamUtil.closeInputStream(is);
            CloseStreamUtil.closeOutputStream(os);
        }
    }

}
